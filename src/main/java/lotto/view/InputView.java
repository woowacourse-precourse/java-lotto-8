package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public final class InputView {
    private InputView() {}

    public static String readPurchaseAmountLine() {
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine();
    }

    public static List<String> readWinningNumbersLine() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        String line = Console.readLine();
        return Arrays.asList(line.split(","));
    }
    public static String readBonusNumberLine() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return Console.readLine();
    }
}