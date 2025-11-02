package lotto.Service;

public class Totalvalidate extends ValidateInput {
    public static Integer totalValidateMoney(String money){
        validateNumber(money);
        validateNull(money);
        int intMoney = changeToInt(money);
        validateThousand(intMoney);
        return intMoney;
    }
}
