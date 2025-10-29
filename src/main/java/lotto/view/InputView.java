package lotto.view;
import camp.nextstep.edu.missionutils.Console;
public class InputView {
    private static final String PURCHASE_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBER_MESSAGE = "당첨번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_MESSAGE = "보너스번호를 입력해 주세요.";

    public String enterPurchaseAmount(){
        System.out.println("PURCHASE_AMOUNT_MESSAGE = " + PURCHASE_AMOUNT_MESSAGE);
        return Console.readLine();
    }

    public String winningNumberInput(){
        System.out.println(WINNING_NUMBER_MESSAGE);
        return Console.readLine();
    }

    public String bonusNumberInput(){
        System.out.println(BONUS_NUMBER_MESSAGE);
        return Console.readLine();
    }
}
