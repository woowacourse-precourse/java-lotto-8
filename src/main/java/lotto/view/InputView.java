package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.model.Lotto;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    private static final String NUMBER_DIVIDER = ",";
    private InputValidator inputValidator;

    public InputView(InputValidator inputValidator){
        this.inputValidator = inputValidator;
    }

    public Integer insertMoney(){
        String inputMoney;
        do {
            ViewEnum.INPUT_MONEY_MSG.print();
            inputMoney = Console.readLine();
        }while(!inputValidator.valMoney(inputMoney));
        return Integer.parseInt(inputMoney);
    }
}
