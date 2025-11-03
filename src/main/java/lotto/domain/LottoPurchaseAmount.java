package lotto.domain;

public class LottoPurchaseAmount {

    private static final int TICKET_PRICE_WON = 1_000;
    private static final int MIN_PURCHASE_WON = TICKET_PRICE_WON;
    private static final int MAX_PURCHASE_WON = 10_000_000;

    private final int amount;

    public LottoPurchaseAmount(final String amount) {
        String trimmedAmount = validatePurchaseAmountNonBlank(amount);
        validatePurchaseAmountDigits(trimmedAmount);
        final int parseIntAmount = parseInt(amount);
        validateRange(parseIntAmount);
        validateUnit(parseIntAmount);
        this.amount = parseInt(amount);
    }

    private String validatePurchaseAmountNonBlank(final String amount) {
        if (amount == null || amount.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 비어있거나 공백일 수 없습니다.");
        }
        return amount.strip();
    }

    private void validatePurchaseAmountDigits(final String amount) {
        if (!amount.chars()
                .allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("[ERROR] 구입금액에 문자를 입력할 수 없습니다.");
        }
    }

    private static void validateRange(final int amount) {
        if (amount < MIN_PURCHASE_WON || amount > MAX_PURCHASE_WON) {
            throw new IllegalArgumentException("[ERROR] 구입금액 범위를 벗어났습니다. 1,000원 ~ 10,000,000원 내 금액을 입력해주세요.");
        }
    }

    private static void validateUnit(final int amount) {
        if (amount % TICKET_PRICE_WON != 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 1,000원 단위로 입력해주세요.");
        }
    }


    private int parseInt(String amount) {
        return Integer.parseInt(amount);
    }

    public int getAmount() {
        return amount;
    }
}
