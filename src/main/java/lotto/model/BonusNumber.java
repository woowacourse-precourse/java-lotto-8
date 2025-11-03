package lotto.model;

import lotto.model.exception.ModelErrorMessage;

public record BonusNumber(int number) {

    public BonusNumber {
        validate(number);
    }
    
    public static BonusNumber of(final int number) {
        return new BonusNumber(number);
    }

    private void validate(final int number) {
        if (number < LottoFeature.MIN_NUMBER || number > LottoFeature.MAX_NUMBER) {
            throw new IllegalArgumentException(ModelErrorMessage.OUT_OF_LOTTO_NUMBER_RANGE.getMessage());
        }
    }
}
