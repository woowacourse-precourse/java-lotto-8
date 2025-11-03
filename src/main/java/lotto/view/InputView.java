package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String INPUT_MONEY_MESSAGE = "구입금액을 입력해 주세요.";

    // == 입력 요청 메서드 == //
    public String askForMoney() {
        printInputMoneyMessage();
        return readLine();
    }

    // == 메시지 출력 메서드 == //
    private void printInputMoneyMessage() {
        System.out.println(INPUT_MONEY_MESSAGE);
    }

    // == 입력 메서드 == //
    private String readLine() {
        return Console.readLine();
    }
}
