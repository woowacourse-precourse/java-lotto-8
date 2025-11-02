package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.util.Parser;

public class InputView {
    private static final String PURCHASE_MONEY_PROMPT = "구입 금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_PROMPT = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "보너스 번호를 입력해 주세요.";
    private static final String COMMA = ",";

    private InputView() {
    }

    public static int getPurchaseLotto() {
        System.out.println(PURCHASE_MONEY_PROMPT);
        String input = Console.readLine();
        return Parser.getInteger(input);
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println(WINNING_NUMBERS_PROMPT);
        String input = Console.readLine();
        return Parser.getIntegers(input, COMMA);
    }

    public static int readBonusNumber() {
        System.out.println(BONUS_NUMBER_PROMPT);
        String input = Console.readLine();
        return Parser.getInteger(input);
    }
}
