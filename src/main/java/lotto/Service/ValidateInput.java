package lotto.Service;

import lotto.Lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ValidateInput {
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
    protected static void validateNum(String money){
        if (money.matches(".*[^0-9,].*")){
            throw new IllegalArgumentException("숫자와 쉼표 이외의 문자는 입력할 수 없습니다. 공백도 불가합니다.");
        }
    }
    protected static void validateSize(List<Integer> List){
        if (List.size() != 6){
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }
    }
    protected static void validateRange(List<Integer> listNum){
        for (int num : listNum){
            if (num < 1 || num > 45){
                throw new IllegalArgumentException("1~45 사이의 숫자만 가능합니다.");
            }
        }
    }
    protected static void validateDuplicate(List<Integer> listNum){
        Set<Integer> set = new HashSet<>(listNum);
        if (set.size() != listNum.size()){
            throw new IllegalArgumentException("로또 번호에 중복된 숫자가 있습니다.");
        }
    }
//        - 1~45사이의 숫자가 아닌 수가 들어간 경우
    protected static void validateBonusRange(int number){
        if (number < 1 || number > 45){
            throw new IllegalArgumentException("보너스 숫자는 1~45 사이의 숫자만 가능합니다.");
        }
    }

//    - 당첨번호와 중복된 번호가 들어간 경우
    protected static void validateBonusDuration(int number, Lotto lotto){
        List<Integer> listNum = lotto.getNumbers();
        if (listNum.contains(number)){
            throw new IllegalArgumentException("당첨번호와 보너스 번호가 중복됩니다.");
        }
    }

}
