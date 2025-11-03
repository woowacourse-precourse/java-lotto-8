package lotto.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {

    public String readPurchaseMoney() {
        System.out.println(OutputMessages.PURCHASE_MONEY_HEADER);
        return readLine();
    }

    public String readWinning() {
        System.out.println(OutputMessages.WINNING_HEADER);
        return readLine();
    }

    public String readBonus() {
        System.out.println(OutputMessages.BONUS_HEADER);
        return readLine();
    }
}
