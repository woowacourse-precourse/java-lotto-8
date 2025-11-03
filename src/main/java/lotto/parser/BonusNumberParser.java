package lotto.parser;

public class BonusNumberParser {
    public static int parse(String numberInput) {
        validateBonusNumber(numberInput);
        return Integer.parseInt(numberInput);
    }

    public static void validateBonusNumber(String numberInput) {
        int number;
        try {
            number = Integer.parseInt(numberInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 자연수여야 합니다.");
        }

        if(number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
