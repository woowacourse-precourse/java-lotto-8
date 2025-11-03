package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class LottoInputView {
    private static final String INPUT_AMOUNT_MESSAGE = "구입 금액을 입력해 주세요.";
    private static final String INPUT_WINNING_LOTTO_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요.";

    private static final String WINNING_LOTTO_SEPARATOR = ",";

    public String inputAmount() {
        printMessage(INPUT_AMOUNT_MESSAGE);
        return Console.readLine();
    }

    public List<String> inputWinningLotto() {
        printMessage(INPUT_WINNING_LOTTO_MESSAGE);
        String input = Console.readLine();
        return List.of(input.split(WINNING_LOTTO_SEPARATOR));
    }

    public String inputBonusNumber() {
        printMessage(INPUT_BONUS_NUMBER_MESSAGE);
        return Console.readLine();
    }

    private void printMessage(String message) {
        System.out.println(message);
    }

    public void close() {
        Console.close();
    }
}
