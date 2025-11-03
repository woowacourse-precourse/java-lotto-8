package lotto.support;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.WinningNumbers;

import java.util.List;

public class InputView {
    private InputView() {}

    public static int readPurchaseMoney() {
        System.out.println("구입 금액을 입력해 주세요.");
        String s = Console.readLine();
        int purchaseMoney = Parser.parseInt(s);
        Validator.validatePurchase(purchaseMoney);

        return purchaseMoney;
    }

    public static WinningNumbers readWinningNums() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String s1 = Console.readLine();
        List<Integer> winningNums = Parser.parseWinningNums(s1);

        System.out.println("보너스 번호를 입력해 주세요.");
        String s2 = Console.readLine();
        int bonusNum = Parser.parseBoundedInt(s2);

        return WinningNumbers.create(winningNums, bonusNum);
    }
}
