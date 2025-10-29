package view;

import camp.nextstep.edu.missionutils.Console;
import constant.Constant;

public class InputView {
    public static String inputPurchaseAmount() {
        System.out.println(Constant.MessageConstants.INPUT_PURCHASE_PROMPT);
        return Console.readLine();
    }

}
