package lotto.domain;

public class PurchaseAmount {
    private static final String ERROR_PURCHASE_AMOUNT_UNIT = "1,000원 단위로 입력해야 합니다.";
    private static final String ERROR_INVALID_NUMBER_FORMAT = "숫자만 입력할 수 있습니다.";

    private static final long LOTTO_AMOUNT = 1000L;

    private final long amount;

    private PurchaseAmount(long amount) {
        validateMultipleOfThousand(amount);
        this.amount = amount;
    }

    public static PurchaseAmount from(long amount) {
        return new PurchaseAmount(amount);
    }

    public static PurchaseAmount fromInput(String input) {
        try {
            long amount = Long.parseLong(input.trim());
            return from(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_INVALID_NUMBER_FORMAT, e);
        }
    }

    public int purchasedLottoCount() {
        return (int) (amount / LOTTO_AMOUNT);
    }

    public long getAmount() {
        return amount;
    }

    private void validateMultipleOfThousand(long amount) {
        if (isNotMultipleOfThousand(amount)) {
            throw new IllegalArgumentException(ERROR_PURCHASE_AMOUNT_UNIT);
        }
    }

    private boolean isNotMultipleOfThousand(long amount) {
        return amount / LOTTO_AMOUNT < 1 || amount % LOTTO_AMOUNT != 0;
    }
}
