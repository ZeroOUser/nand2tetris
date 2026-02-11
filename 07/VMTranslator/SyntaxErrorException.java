public class SyntaxErrorException extends Exception {
    public SyntaxErrorException() {
        super();
    }
    public SyntaxErrorException(String message) {
        super(message);
    }
    public SyntaxErrorException(String message, Throwable cause) {
        super(message, cause);
    }
}