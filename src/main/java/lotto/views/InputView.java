package lotto.views;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String readMoneyInput() {
        System.out.println("구매금액을 입력해 주세요.");
        return Console.readLine();
    }

    public String readWinningNumbersInput() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public String readBonusNumberInput() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return Console.readLine();
    }
}
