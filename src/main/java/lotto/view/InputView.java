package lotto.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {

    public String readPurchaseMoney() {
        System.out.println(OutputMessages.PURCHASE_MONEY_HEADER.getOutputMessage());
        return readLine();
    }

    public String readWinning() {
        System.out.println(OutputMessages.WINNING_HEADER.getOutputMessage());
        return readLine();
    }

    public String readBonus() {
        System.out.println(OutputMessages.BONUS_HEADER.getOutputMessage());
        return readLine();
    }
}
