package lotto.domain;

public class LottoValidator {
    public static final String SEPERATOR = ",";

    public void isValidatePurchaseAmount(String s) {
        int amount;

        try {
            amount = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("[ERROR] 숫자로 된 금액을 입력하세요");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 양수로 된 금액을 입력하세요.");
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 1000원 단위의 금액을 입력하세요.");
        }
    }

    public void isValidateWinningNumber(String s) {
        if (s.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 올바른 당첨 번호를 입력하세요.");
        }
        if (!s.contains(seperator)) {
            throw new IllegalArgumentException("[ERROR] 올바른 구분자를 입력하세요.");
        }
    }

    public void isValidateLotto(Lotto lotto) {
        if (lotto.getNumbers().size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }
}
