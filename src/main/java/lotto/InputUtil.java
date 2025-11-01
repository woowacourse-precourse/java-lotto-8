package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class InputUtil {

    public static String readAmount() {
        while (true) {
            try {
                OutputUtil.amountInputExplanation();
                String amount = Console.readLine();
                if(AmountInputFormatUtil.checkValidation(amount)) {
                    return amount;
                }
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    public static List<Integer> readWinningNumber() {
        while (true) {
            try {
                OutputUtil.winningNumberInputExplanation();
                String winningNumber = Console.readLine();
                return WinningNumberInputFormatUtil.parseLottoNumber(winningNumber);
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    public static int readBonusNumber() {
        while (true) {
            try {
                OutputUtil.bonusNumberInputExplanation();
                String bonusNumber = Console.readLine();
                if(BonusNumberInputFormatUtil.checkValidation(bonusNumber)) {
                    return Integer.parseInt(bonusNumber);
                }
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }


}
