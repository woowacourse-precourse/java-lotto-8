package lotto.view.inputview.payinputview;

import camp.nextstep.edu.missionutils.Console;
import lotto.view.exception.InputException;
import lotto.view.validate.InputValidate;

public class ConsolePayInputView implements PayInputView {
    @Override
    public int inputPayMoney() {
        String number = Console.readLine().trim();
        try{
            InputValidate.validateIsNumber(number);
            InputValidate.validateInsufficientPurchaseAmountNumber(Integer.parseInt(number));
        }catch(InputException e){
            System.out.println(e.getMessage() + " 재입력 해주세요.");
            return inputPayMoney();
        }
        return Integer.parseInt(number)/1000;
    }
}
