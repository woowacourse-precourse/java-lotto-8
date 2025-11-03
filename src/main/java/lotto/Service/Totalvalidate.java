package lotto.Service;

import java.util.List;

public class Totalvalidate extends ValidateInput {
    public static Integer totalValidateMoney(String money){
        validateNumber(money);
        validateNull(money);
        int intMoney = changeToInt(money);
        validateThousand(intMoney);
        return intMoney;
    }
    public static void totalValidateMun(String number) {
        validateNull(number);
        validateNum(number);
    }
    public static void validateList(List<Integer> List) {
        validateSize(List);
        validateRange(List);
        validateDuplicate(List);
    }
}
