package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.support.ErrorMessage;

public final class InputView {
    public int readMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String line = Console.readLine();
        if (line == null) throw new IllegalArgumentException(ErrorMessage.PREFIX + "입력이 비어 있습니다.");
        int money = parseInt(line.trim());
        validateMoney(money);
        return money;
    }

    private int parseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "숫자만 입력해야 합니다.");
        }
    }

    private void validateMoney(int money) {
        if (money <= 0) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "구입 금액은 0보다 커야 합니다.");
        }
        if (money % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}


