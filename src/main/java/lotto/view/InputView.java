package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String INPUT_PURCHASE_MONEY_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_NUMBERS_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요.";

    /**
     * 로또 구입 금액을 입력받는다.
     *
     * @return 입력받은 문자열
     */
    public static String readPurchaseMoney() {
        System.out.println(INPUT_PURCHASE_MONEY_MESSAGE);
        return Console.readLine();
    }

    /**
     * 당첨 번호들을 입력받는다.
     *
     * @return 입력받은 문자열 ( ',' 로 구분)
     */
    public static String readWinningNumbers() {
        printNewLine();

        System.out.println(INPUT_WINNING_NUMBERS_MESSAGE);
        return Console.readLine();
    }

    /**
     * 보너스 번호를 입력받는다.
     *
     * @return 입력받은 문자열
     */
    public static String readBonusNumbers() {
        printNewLine();

        System.out.println(INPUT_BONUS_NUMBER_MESSAGE);
        return Console.readLine();
    }

    /**
     * 새로운 빈 줄을 출력하여 줄바꿈을 한다.
     */
    private static void printNewLine() {
        System.out.println();
    }
}
