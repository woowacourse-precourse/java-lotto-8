package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.Parsers;

public class InputView {
    public String readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return Parsers.trim(Console.readLine());
    }


    public String readWinningCsv() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        return Parsers.trim(Console.readLine());
    }


    public String readBonus() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return Parsers.trim(Console.readLine());
    }
}
