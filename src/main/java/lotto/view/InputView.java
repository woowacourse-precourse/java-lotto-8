package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public void printInputMoney() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public String getMoney() {
        return Console.readLine().trim();
    }

    public void printInputLottoNumber() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public String getLottoNumber() {
        return Console.readLine().trim();
    }

    public void printInputBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public String getBonusNumber() {
        return Console.readLine().trim();
    }
}
