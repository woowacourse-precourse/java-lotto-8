package lotto.view;

import static lotto.constant.ErrorMessage.INPUT_BLANK;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;
import lotto.input.InputValidator;

public final class InputView {

    private static final String PURCHASE_AMOUNT_GUIDE = "구입금액을 입력해 주세요.";
    private static final String PURCHASED_COUNT_MESSAGE = "%d개를 구매했습니다.";
    private static final String WINNING_NUMBERS_GUIDE = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_GUIDE = "보너스 번호를 입력해 주세요.";

    public String requestPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_GUIDE);
        return readLine();
    }

    public void printPurchasedCount(int count) {
        System.out.printf(PURCHASED_COUNT_MESSAGE + "%n", count);
    }

    public String requestWinningNumbers() {
        System.out.println(WINNING_NUMBERS_GUIDE);
        return readLine();
    }

    public String requestBonusNumber() {
        System.out.println(BONUS_NUMBER_GUIDE);
        return readLine();
    }

    private String readLine() {
        try {
            String input = Console.readLine().strip();
            InputValidator.validateNotBlank(input);
            return input;
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(INPUT_BLANK.getMessage());
        }
    }
}
