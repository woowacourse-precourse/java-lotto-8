package lotto;

public class Validator {
    public static void validatePrice(String inputPrice) {
        //null 또는 공백 입력
        if(inputPrice==null||inputPrice.trim().equals("")) {
            throw new IllegalArgumentException("[ERROR] 금액을 입력해주세요.");
        }
        //숫자가 아닐 때
        try{
            Integer.parseInt(inputPrice);

        }catch (NumberFormatException e){
            throw new IllegalArgumentException("[ERROR] 숫자가 아닙니다.");
        }
        int price = Integer.parseInt(inputPrice);
        //0보다 작거나 같을 때
        if(price<=0){
            throw new IllegalArgumentException("[ERROR] 양수인 금액을 입력하세요.");
        }
        //1000으로 안 나눠떨어질 때
        if(price%1000!=0){
            throw new IllegalArgumentException("[ERROR] 금액은 1000원 단위여야합니다.");
        }
    }

}
