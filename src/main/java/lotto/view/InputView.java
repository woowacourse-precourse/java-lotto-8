package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public void printInputMoney() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public String getMoney() {
        return Console.readLine().trim();
    }
}
