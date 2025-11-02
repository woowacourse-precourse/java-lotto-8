package lotto.view.inputview.payinputview;

import camp.nextstep.edu.missionutils.Console;
import lotto.view.exception.NotNumberInputException;
import lotto.view.validate.InputValidate;

public class ConsolePayInputView implements PayInputView {
    @Override
    public int inputPayMoney() {
        String number = Console.readLine();
        try{
            InputValidate.validateIsNumber(number);
        }catch(NotNumberInputException e){
            System.out.println(e.getMessage());
            return inputPayMoney();
        }
        return Integer.parseInt(number);
    }
}
