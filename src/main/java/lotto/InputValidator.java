package lotto;

public class InputValidator {

    public static void isNullOrEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 아무것도 입력되지 않았습니다. 다시 입력해주세요");
        }
    }

    public static Integer parseToInt(String input) {
        try{
            return Integer.parseInt(input);
        }
        catch(IllegalArgumentException e){
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해주세요.");
        }
    }

    public static Integer dividedByThousand(Integer amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
        return amount / 1000;
    }

}
