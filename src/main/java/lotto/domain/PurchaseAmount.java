package lotto.domain;

import lotto.util.NumberUtils;

public class PurchaseAmount {

    private final static int LOTTO_PRICE = 1000;

    private final int value;

    private PurchaseAmount(int value) {
        this.value = value;
    }

    public static PurchaseAmount of(String input) {
        int num = NumberUtils.parsePositiveInt(input);
        return new PurchaseAmount(num);
    }

    private int parseAndValidateAmount(String input) {
        return NumberUtils.parsePositiveInt(input);
    }
}
