package view;

import camp.nextstep.edu.missionutils.Console;
import constant.Constant;

public class InputView {
    public static String inputPurchaseAmount() {
        System.out.println(Constant.MessageConstants.INPUT_PURCHASE_PROMPT);
        return Console.readLine();
    }
    public static String inputWinningNumbers() {
        System.out.println(Constant.MessageConstants.INPUT_NUMBER_PROMPT);
        return Console.readLine();
    }
    public static String inputBonusNumber() {
        System.out.println(Constant.MessageConstants.INPUT_BOUNS_NUMBER_PROMPT);
        return Console.readLine();
    }

}
