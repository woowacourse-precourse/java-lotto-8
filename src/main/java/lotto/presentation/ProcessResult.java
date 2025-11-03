package lotto.presentation;

public class ProcessResult<T> {
    private final T result;
    private final boolean success;
    private final ErrorMessages message;
    private final Object[] args;

    public ProcessResult(T result, ErrorMessages message, Object[] args) {
        this.result = result;
        this.success = result != null;
        this.message = message;
        this.args = args;
    }

    public static <T> ProcessResult<T> success(T result) {
        return new ProcessResult<>(result, null, null);
    }

    public static <T> ProcessResult<T> error(ErrorMessages message, Object... args) {
        return new ProcessResult<>(null, message, args);
    }

    public T getResult() {
        return result;
    }

    public boolean isSuccess() {
        return success;
    }

    public ErrorMessages getMessage() {
        return message;
    }

    public Object[] getArgs() {
        return args;
    }
}
