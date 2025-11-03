package lotto.util;

public class Validator {
    public static void validatePurchaseAmount(int inputPrice) {

        //0보다 작거나 같을 때
        if(inputPrice<=0){
            throw new IllegalArgumentException("[ERROR] 양수인 금액을 입력하세요.");
        }
        //1000으로 안 나눠떨어질 때
        if(inputPrice%1000!=0){
            throw new IllegalArgumentException("[ERROR] 금액은 1000원 단위여야합니다.");
        }
    }
}
