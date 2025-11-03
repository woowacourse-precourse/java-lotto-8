package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.InputParser;

import java.util.List;

public class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return InputParser.parseAmount(Console.readLine());
    }

    public List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        return InputParser.parseWinningNumbers(Console.readLine());
    }

    public int readBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return InputParser.parseBonusNumber(Console.readLine());
    }
}