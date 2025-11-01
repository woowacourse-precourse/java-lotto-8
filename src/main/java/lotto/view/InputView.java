package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String LOTTO_PURCHASE_MESSAGE = "구입금액을 입력해 주세요.";

    public static int inputPurchasePrice() {
        System.out.println(LOTTO_PURCHASE_MESSAGE);
        return inputNumberValue();
    }

    private static int inputNumberValue() {
        try {
            return Integer.parseInt(inputValue());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자값만 입력 가능합니다.");
        }
    }

    private static String inputValue() {
        return Console.readLine();
    }
}
