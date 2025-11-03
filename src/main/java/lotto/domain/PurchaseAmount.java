package lotto.domain;

import lotto.constants.LottoConstants;

public class PurchaseAmount {
    private final int amount;

    public PurchaseAmount(String input) {
        int parsedAmount = parseAmount(input);
        validateAmount(parsedAmount);
        this.amount = parsedAmount;
    }

    private int parseAmount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 숫자여야 합니다.");
        }
    }

    private void validateAmount(int amount) {
        validateMinimum(amount);
        validateUnit(amount);
    }

    private void validateMinimum(int amount) {
        if (amount < LottoConstants.LOTTO_PRICE) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 이상이어야 합니다.");
        }
    }

    private void validateUnit(int amount) {
        if (amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public int calculateLottoCount() {
        return amount / LottoConstants.LOTTO_PRICE;
    }

    public int getAmount() {
        return amount;
    }
}

