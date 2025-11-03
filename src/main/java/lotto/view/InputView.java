package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static final String LOTTO_PURCHASE_MESSAGE = "구입금액을 입력해 주세요.";
    public static final String WINNING_LOTTO_NUMBER_MESSAGE = System.lineSeparator() + "당첨 번호를 입력해 주세요.";
    public static final String BONUS_NUMBER_MESSAGE = System.lineSeparator() + "보너스 번호를 입력해 주세요.";

    public String readLottoPurchasePrice() {
        return readInput(LOTTO_PURCHASE_MESSAGE);
    }

    public String readWinningLottoNumber() {
        return readInput(WINNING_LOTTO_NUMBER_MESSAGE);
    }

    public String readBonusNumber() {
        return readInput(BONUS_NUMBER_MESSAGE);
    }

    private String readInput(String message) {
        System.out.println(message);
        String input = Console.readLine();
        InputValidator.validateBlankValue(input);
        return input;
    }
}
