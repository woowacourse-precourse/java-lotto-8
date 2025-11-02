package lotto.Service;

public class totalvalidate extends validateInput {
    public static Integer totalValidateMoney(String money){
        validateNumber(money);
        validateNull(money);
        int intMoney = changeToInt(money);
        validateThousand(intMoney);
        return intMoney;
    }
}
