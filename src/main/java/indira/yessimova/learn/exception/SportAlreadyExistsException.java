package indira.yessimova.learn.exception;

public class SportAlreadyExistsException extends RuntimeException {

    public SportAlreadyExistsException(String sportName) {
        super("Sport with title '" + sportName + "' already exists");
    }
}
