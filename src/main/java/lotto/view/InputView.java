package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String MONEY_INPUT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String WIN_LOTTO_INPUT_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_INPUT_MESSAGE = "보너스 번호를 입력해 주세요.";

    public final String readMoneyInput() {
        System.out.println(MONEY_INPUT_MESSAGE);
        return Console.readLine();
    }

    public final String readWinLottoInput() {
        System.out.println(WIN_LOTTO_INPUT_MESSAGE);
        return Console.readLine();
    }

    public final String readBonusInput() {
        System.out.println(BONUS_INPUT_MESSAGE);
        return Console.readLine();
    }
}
