package lotto.Service;

public class validateInput {
    protected static void validateNumber(String money){
        if (!money.matches("[0-9]+")){
            throw new IllegalArgumentException("숫자가 아닌 문자가 포함되어 있습니다.");
        }
    }

    protected static void validateNull(String money){
        if (money==null || money.isBlank()){
            throw new IllegalArgumentException("값이 없습니다.");
        }
    }

    protected static void validateThousand(int money) {
        if (money % 1000 !=0 ){
            throw new IllegalArgumentException("금액이 1000으로 떨어져야 합니다. 다시 입력해 주세요.");
        }
    }

    protected static Integer changeToInt(String money){
        try {
            return Integer.parseInt(money);
        } catch (Exception e) {
            throw new NumberFormatException("숫자 변환에 실패했습니다.");
        }

    }
}
