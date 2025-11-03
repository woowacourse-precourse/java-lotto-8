package lotto.adapter.in;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputView {

    public String readPayAmount(){
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine().trim();
    }

    public String readWinningLottoNumbers(){
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine().trim();
    }

    public String readBonusNumber(){
        System.out.println("보너스 번호를 입력해 주세요.");
        return Console.readLine().trim();
    }

    private void printBeforePrompt(){
        System.out.println();
    }

}
