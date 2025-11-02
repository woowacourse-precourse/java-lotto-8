package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public final class InputView {
    private InputView() {}

    public static String readPurchaseAmountLine() {
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine();
    }
}