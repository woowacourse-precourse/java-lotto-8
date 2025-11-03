package lotto.model;

public class PurchaseAmount {
    private static final int UNIT = 1_000;

    private final int value;

    private PurchaseAmount(int value) {
        validateUnit(value);
        this.value = value;
    }

    public static PurchaseAmount from(String raw) {
        validateNotBlank(raw);
        int value = parseToInt(raw);
        validateMin(value);
        return new PurchaseAmount(value);
    }

    public int toTicketCount() {
        return value / UNIT;
    }

    private static void validateNotBlank(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액을 입력해 주세요.");
        }
    }

    private static int parseToInt(String raw) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private static void validateMin(int value) {
        if (value < UNIT) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
        }
    }

    private static void validateUnit(int value) {
        if (value % UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}
