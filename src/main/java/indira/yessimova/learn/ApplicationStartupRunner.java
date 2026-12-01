package indira.yessimova.learn;

import indira.yessimova.learn.service.LoadProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ApplicationStartupRunner implements CommandLineRunner {
    @Autowired
    private LoadProductsService loadUsersService;

    @Override
    public void run(String... args) throws Exception {
        loadUsersService.loadUsers();
    }
}
