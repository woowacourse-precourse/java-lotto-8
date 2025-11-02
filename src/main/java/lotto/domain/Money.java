package lotto.domain;

import lotto.error.ErrorMessage;
import lotto.common.LottoConstants;

public class Money {

    private final int amount;

    public Money(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount){
        validatePositive(amount);
        validateUnit(amount);
    }

    private void validatePositive(int amount) {
        if (amount <= LottoConstants.MIN_MONEY_AMOUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_MONEY_POSITIVE.message());
        }
    }

    private void validateUnit(int amount){
        if (amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_MONEY_UNIT.message());
        }
    }

    public int calculateLottoCount(){
        return amount / LottoConstants.LOTTO_PRICE;
    }

    public int getAmountForCalculation(){
        return amount;
    }

    public ProfitRate calculateProfitRate(PrizeMoney totalPrize) {
        return ProfitRate.from(totalPrize, this);
    }
}
