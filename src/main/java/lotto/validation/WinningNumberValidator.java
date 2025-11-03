package lotto.validation;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class WinningNumberValidator extends AbstractValidator<String> {

    private static final int LOTTO_MIN_NUMBER = 1;
    private static final int LOTTO_MAX_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    @Override
    public void validate(String input) {
        validateNotEmpty(input);

        // 로또 번호가 6개가 아닐 시 예외
        String[] tokens = input.trim().split(",");
        if (tokens.length != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_LOTTO_NUMBER_INVALID_COUNT.getMessage());
        }

        // 정수 외 입력이 있을 시 예외
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(parseInt(token.trim()));
        }

        // 로또 번호 중 1~45가 아닌 값이 있을 시 예외
        for (Integer number : numbers) {
            validateNumberInRange(number, LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER,
                    ErrorMessage.ERROR_LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
        }

        // 중복된 로또 번호가 있을 시 예외
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_LOTTO_NUMBER_DUPLICATED.getMessage());
        }
    }

    public List<Integer> getWinningNumbers(String input) {
        validate(input);

        String[] tokens = input.trim().split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token.trim()));
        }

        return numbers;
    }
}
