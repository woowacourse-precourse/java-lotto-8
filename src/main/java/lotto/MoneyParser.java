package lotto;

public class MoneyParser {
    public static final int LOTTO_PRICE = 1000;

    public int parseMoney(String Input) {
        parseString(Input);

        int money;
        try {
            money = Integer.parseInt(Input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양의 정수여야 합니다.", e);
        }

        validateMoney(money);
        return money;
    }

    private void parseString(String Input) {
        if (Input == null) {
            throw new IllegalArgumentException("[ERROR] 금액 입력이 null이면 안됩니다.");
        }
        if (Input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 금액은 비어 있을 수 없습니다.");
        }
    }

    private void validateMoney(int money) {
        if (money < LOTTO_PRICE || money % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양의 정수여야 합니다.");
        }
    }
}

