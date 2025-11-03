package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private final static String PURCHASE_INPUT_MESSAGE = "구입금액을 입력해 주세요.";
    private final static String WINNING_LOTTO_INPUT_MESSAGE = "당첨 번호를 입력해 주세요.";
    private final static String BONUS_NUMBER_INPUT_MESSAGE = "보너스 번호를 입력해 주세요.";

    public static String getPurchaseAmount() {
        System.out.println(PURCHASE_INPUT_MESSAGE);
        return Console.readLine();
    }

    public static String getWinningLotto() {
        System.out.println();
        System.out.println(WINNING_LOTTO_INPUT_MESSAGE);
        return Console.readLine();
    }

    public static String getBonusNumber() {
        System.out.println();
        System.out.println(BONUS_NUMBER_INPUT_MESSAGE);
        return Console.readLine();
    }
}
