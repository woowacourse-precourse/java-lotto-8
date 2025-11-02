package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Money;
import lotto.domain.WinningNumbers;
import lotto.util.Parser;

import java.util.List;

public final class InputView {
    private InputView() {}

    public static Money readMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        int amount = Parser.parsePositiveInt(Console.readLine());
        return Money.of(amount);
    }

    public static WinningNumbers readWinning() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        List<Integer> main = Parser.parseSixNumbersCsv(Console.readLine());
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        int bonus = Parser.parsePositiveInt(Console.readLine());
        return new WinningNumbers(main, bonus);
    }
}