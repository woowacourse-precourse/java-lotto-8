package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static final String PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    public static final String WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    public static final String BONUS_NUMBER = "보너스 번호를 입력해 주세요.";


    public String getPurchaseAmount(){
        System.out.println(PURCHASE_AMOUNT);
        return Console.readLine();
    }

    public String getWinningNumbers(){
        System.out.println(WINNING_NUMBERS);
        return Console.readLine();
    }

    public String getBonusNumber(){
        printBlank();
        System.out.println(BONUS_NUMBER);
        return Console.readLine();
    }

    private void printBlank(){
        System.out.println();
    }
}