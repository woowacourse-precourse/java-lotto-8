package lotto.domain;

import java.util.List;

public record BasicNumbers(
        List<Integer> numbers
) {

    private static final int BASIC_NUMBER_COUNT = 6;

    public BasicNumbers {
        validateBasicNumbers(numbers);
    }

    private void validateBasicNumbers(List<Integer> basicNumbers) {
        validateNumbersSize(basicNumbers);

        for (Integer basicNumber : basicNumbers) {
            validateNumberRange(basicNumber);
        }
    }

    private void validateNumbersSize(List<Integer> numbers) {
        if (numbers.size() != BASIC_NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format("당첨 번호는 %d개여야 합니다.", BASIC_NUMBER_COUNT));
        }
    }

    private void validateNumberRange(int number) {
        if (number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER) {
            throw new IllegalArgumentException(
                    String.format("당첨 번호는 %d이상 %d이하여야 합니다.", LottoConstants.MIN_NUMBER, LottoConstants.MAX_NUMBER));
        }
    }

    public boolean hasNumber(int target) {
        if (numbers.contains(target)) {
            return true;
        }
        return false;
    }
}
