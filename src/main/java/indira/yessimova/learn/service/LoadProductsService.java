package indira.yessimova.learn.service;

import indira.yessimova.learn.db.entity.Product;
import indira.yessimova.learn.db.repo.ProductRepository;
import indira.yessimova.learn.model.ProductDto;
import indira.yessimova.learn.model.ProductsPageDto;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.BaseSubscriber;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class LoadProductsService {
    private final WebClient webClient;
    private final ProductRepository productRepository;
    private static final String source = "https://dummyjson.com";
    private final Logger logger = LoggerFactory.getLogger(LoadProductsService.class);

    public LoadProductsService(ProductRepository userRepository) {
        webClient = WebClient.builder().baseUrl(source).build();
        this.productRepository = userRepository;
    }

    public void loadUsers() {
        webClient.get()
                .uri("/products")
                .accept(MediaType.APPLICATION_JSON) // Or MediaType.APPLICATION_NDJSON
                .retrieve()
                // dummyjson.com/products returns a wrapper object
                // {"products": [...], "total":, "skip":, "limit":},
                // not a bare JSON array, so it must be read as a single
                // object and the "products" list flattened into a Flux.
                .bodyToMono(ProductsPageDto.class)
                .flatMapMany(page -> Flux.fromIterable(page.products()))
                .flatMap(this::process)
                .subscribe(new BaseSubscriber<Product>() {
                    private int count = 0;
                    private final int limit = 20;

                    @Override
                    protected void hookOnSubscribe(Subscription subscription) {
                        // backpressure
                        request(limit); // Request first 20 instead of unbounded
                        logger.debug("requested first {} records", limit);
                    }

                    @Override
                    protected void hookOnNext(Product value) {
                        if (++count % limit == 0) {
                            request(limit); // Request next batch of 20
                            logger.debug("request next {} records", limit);
                        }
                    }

                    @Override
                    protected void hookOnError(Throwable throwable) {
                        logger.error("Failed to load products", throwable);
                    }
                });
    }

    private Mono<Product> process(ProductDto productDto) {
        return productRepository.save(new Product(
                productDto.id(),
                productDto.title(),
                productDto.description(),
                productDto.category(),
                productDto.discountPercentage(),
                productDto.rating(),
                productDto.brand()));
    }
}
