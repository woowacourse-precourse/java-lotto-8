package lotto.Service;

import lotto.Lotto;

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
    public static Integer validateBonusNumber(String number, Lotto lotto) {
        validateNull(number);
        validateNumber(number);
        int intBonusNumber = changeToInt(number);
        validateBonusRange(intBonusNumber);
        validateBonusDuration(intBonusNumber, lotto);
        return intBonusNumber;
    }
}
