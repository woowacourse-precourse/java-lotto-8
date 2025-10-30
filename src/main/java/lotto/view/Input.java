package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class Input {
    private static final String INPUT_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String INPUT_WIN_NUMBERS_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_MESSAGE = "보너스 번호를 입력해 주세요.";


    public static String readAmount() {
        System.out.println(INPUT_AMOUNT_MESSAGE);
        return Console.readLine().trim();
    }

    public static String readWinNumbers() {
        System.out.println(INPUT_WIN_NUMBERS_MESSAGE);
        return Console.readLine().trim();
    }

    public static String readBonus() {
        System.out.println(INPUT_BONUS_MESSAGE);
        return Console.readLine().trim();
    }
}
