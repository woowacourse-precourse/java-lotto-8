package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public int inputPurchase() {
        return parseInt(Console.readLine());
    }

    public String inputWinningLotto() {
        return Console.readLine().trim();
    }

    public int inputBonusNumber() {
        return parseInt(Console.readLine());
    }

    private int parseInt(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }
}
