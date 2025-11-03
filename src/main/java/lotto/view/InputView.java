package lotto.view;


import camp.nextstep.edu.missionutils.Console;

public final class InputView {
    private InputView() {}

    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String raw = Console.readLine().trim();
        return Integer.parseInt(raw);
    }

    public static String readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        return Console.readLine().trim();
    }

    public static String readBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        return Console.readLine().trim();
    }
}
