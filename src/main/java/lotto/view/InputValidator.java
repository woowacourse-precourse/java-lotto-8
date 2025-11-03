package lotto.view;

public class InputValidator {

    private static final String ERROR_PREFIX = "[ERROR] ";

    public boolean valMoney(String target) {
        if (target == null || target.isBlank()) {
            printError("입력값이 비어 있습니다.");
            return false;
        }

        int money;
        try {
            money = Integer.parseInt(target);
        } catch (NumberFormatException e) {
            printError("유효하지 않은 숫자 형식입니다.");
            return false;
        }

        if (money <= 0) {
            printError("구입 금액은 0보다 커야 합니다.");
            return false;
        }

        if (money % 1000 != 0) {
            printError("구입 금액은 1000원 단위여야 합니다.");
            return false;
        }

        return true;
    }

    public boolean valLottoNumbers(String[] numbers) {
        if (numbers == null || numbers.length == 0) {
            printError("입력값이 비어 있습니다.");
            return false;
        }

        if (numbers.length != 6) {
            printError("로또 번호는 6개여야 합니다.");
            return false;
        }
        boolean[] seen = new boolean[46]; // 1~45
        for (String num : numbers) {
            if(!isNumber(num)) return false;
            int n = Integer.parseInt(num.trim());
            if (n < 1 || n > 45) {
                printError("로또 번호는 1부터 45 사이의 숫자여야 합니다.");
                return false;
            }
            if (seen[n]) {
                printError("로또 번호에 중복된 숫자가 있습니다.");
                return false;
            }
            seen[n] = true;
        }

        return true;
    }

    public boolean valBonus(String target) {
        if (target == null || target.isBlank()) {
            printError("입력값이 비어 있습니다.");
            return false;
        }

        try {
            int num = Integer.parseInt(target.trim());
            if (num < 1 || num > 45) {
                printError("보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
                return false;
            }
        } catch (NumberFormatException e) {
            printError("숫자만 입력 가능합니다.");
            return false;
        }

        return true;
    }

    private boolean isNumber(String number){
        try{
            Integer.parseInt(number.trim());
        }catch (Exception e){
            printError("숫자만 입력 가능합니다.");
            return false;
        }
        return true;
    }

    private void printError(String message) {
        System.out.println(ERROR_PREFIX + message);
    }
}
