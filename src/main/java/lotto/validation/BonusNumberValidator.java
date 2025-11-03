package lotto.validation;

import java.util.List;

public class BonusNumberValidator extends AbstractValidator<Integer> {

    private static final int LOTTO_MIN_NUMBER = 1;
    private static final int LOTTO_MAX_NUMBER = 45;
    private final List<Integer> winningNumbers;

    public BonusNumberValidator(List<Integer> winningNumbers) {
        this.winningNumbers = winningNumbers;
    }

    @Override
    public void validate(Integer bonusNumber) {
        // 보너스 번호가 1~45가 아닌 값일 시 예외
        validateNumberInRange(bonusNumber, LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER,
                ErrorMessage.ERROR_LOTTO_NUMBER_OUT_OF_RANGE.getMessage());

        // 당첨 번호 중 보너스 번호와 중복되는 값이 있을 시 예외
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_LOTTO_NUMBER_DUPLICATED.getMessage());
        }
    }
}
