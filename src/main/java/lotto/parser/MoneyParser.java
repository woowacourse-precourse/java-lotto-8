package lotto.parser;

public class MoneyParser {
    public static int parse(String numberInput) {
        validateMoney(numberInput);
        return Integer.parseInt(numberInput);
    }

    public static void validateMoney(String numberInput) {
        int number;
        try {
            number = Integer.parseInt(numberInput);
        }
        catch(NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 정수여야 합니다.");
        }

        if(number < 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 양수여야 합니다.");
        }

        if(number % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1000 단위여야 합니다.");
        }
    }
}
