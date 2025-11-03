package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public String readPurchaseAmount() {
        System.out.println("구입 금액을 입력해 주세요. 로또 하나당 가격은 1000원 입니다.");
        return Console.readLine();
    }

    public String readWinnerNumber() {
        System.out.println("당첨 번호 6자리를 입력해주세요.");
        return Console.readLine();
    }

    public String readBonusNumber() {
        System.out.println("보너스 번호를 한자리 입력해 주세요.");
        return Console.readLine();
    }
}
