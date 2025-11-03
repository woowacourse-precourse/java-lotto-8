package lotto;

public class Validation {

    static int validateAmount(String s) {
        String v = s.replaceAll("[ ,]+", "");
        if (!v.matches("[0-9]+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
        int amount = Integer.parseInt(v);
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
        return amount;
    }
}
