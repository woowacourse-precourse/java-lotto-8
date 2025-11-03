package lotto.domain.money;

import lotto.constant.ErrorMessage;
import lotto.dto.request.PurchaseMoneyDto;

public record Money(
    long money
) {
    private static final long LOTTO_UNIT_PRICE = 1000L;
    private static final int MONEY_MIN_VALUE = 0;

    public static Money from(PurchaseMoneyDto purchaseMoneyDto) {
        String money = purchaseMoneyDto.purchaseMoney();

        validateNumberFormat(money);

        long parsedMoney = Long.parseLong(money);
        validateMoneyFormat(parsedMoney);

        return new Money(parsedMoney);
    }

    public long getNumberOfLottoCount() {
        return money / LOTTO_UNIT_PRICE;
    }

    private static void validateMoneyFormat(long money) {
        validateNonNegative(money);
        validateUnit(money);
    }

    private static void validateNonNegative(long money) {
        if (money < MONEY_MIN_VALUE) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_NON_NEGATIVE);
        }
    }

    private static void validateUnit(long money) {
        if (money % LOTTO_UNIT_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_UNIT.formatted(LOTTO_UNIT_PRICE));
        }
    }

    private static void validateNumberFormat(String purchaseMoney) {
        try {
            Long.parseLong(purchaseMoney);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT);
        }
    }

    public Money copy() {
        return new Money(money);
    }
}
