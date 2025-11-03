package lotto.validation;

public abstract class AbstractValidator<T> implements Validator<T> {

    // 빈 문자열, 공백 문자의 입력 예외
    protected void validateNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_EMPTY_INPUT.getMessage());
        }
    }

    // 정수 외의 입력 예외
    protected int parseInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_NOT_INT.getMessage());
        }
    }

    // 범위를 벗어난 값 입력 예외
    protected void validateNumberInRange(int number, int min, int max, String errorMessage) {
        if (number < min || number > max) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
