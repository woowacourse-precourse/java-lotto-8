package lotto.presentation;

public class ProcessResult<T>{
    private final T result;
    private final boolean success;
    private final String message;

    private ProcessResult(T result, String message) {
        this.result = result;
        this.success = message == null;
        this.message = message;
    }

    public static <T> ProcessResult<T> success(T result) {
        return new ProcessResult<>(result, null);
    }

    public static <T> ProcessResult<T> error(String message) {
        return new ProcessResult<>(null, message);
    }

    public T getResult() {
        return result;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
