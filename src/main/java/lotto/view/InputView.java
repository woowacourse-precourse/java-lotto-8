package lotto.view;

import static lotto.common.exception.ErrorMessage.INVALID_NUMBER;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.common.exception.LottoException;
import lotto.common.utils.SplitterUtils;

public class InputView {

    private static final String PROMPT_MONEY_INPUT = "구입금액을 입력해 주세요.";
    private static final String PROMPT_WINNING_NUMBERS_INPUT = "당첨 번호를 입력해 주세요.";
    private static final String PROMPT_BONUS_NUMBER_INPUT = "보너스 번호를 입력해 주세요.";

    private InputView() {
    }

    public static Integer readBuyingMoney() {
        System.out.println();
        System.out.println(PROMPT_MONEY_INPUT);

        try {
            return Integer.parseInt(Console.readLine());
        } catch (final NumberFormatException e) {
            throw new LottoException(INVALID_NUMBER);
        }
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println(PROMPT_WINNING_NUMBERS_INPUT);

        return SplitterUtils.splitByComma(Console.readLine());
    }

    public static Integer readBonusNumber() {
        System.out.println();
        System.out.println(PROMPT_BONUS_NUMBER_INPUT);

        try {
            return Integer.parseInt(Console.readLine());
        } catch (final NumberFormatException e) {
            throw new LottoException(INVALID_NUMBER);
        }
    }
}
