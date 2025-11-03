package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.PurchasePrice;
import lotto.domain.WinnerNumber;
import lotto.util.Splitter;

public class InputView {
    private static final String LOTTO_PURCHASE_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_NUMBER_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요.";
    private static final String NUMBER_FORMAT_ERROR = "[ERROR] 숫자값만 입력 가능합니다.";

    public static PurchasePrice inputPurchasePrice() {
        System.out.println(LOTTO_PURCHASE_MESSAGE);
        try {
            return new PurchasePrice(inputNumberValue());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return inputPurchasePrice();
    }

    public static WinnerNumber inputWinnerNumber() {
        try {
            return new WinnerNumber(inputWinningNumbers(), inputBonusNumber());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return inputWinnerNumber();
        }
    }

    private static Lotto inputWinningNumbers() {
        System.out.println(INPUT_WINNING_NUMBER_MESSAGE);
        try {
            List<Integer> numbers = Splitter.convertToNumbers(Console.readLine());
            return Lotto.from(numbers);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return inputWinningNumbers();
        }
    }

    private static LottoNumber inputBonusNumber() {
        System.out.println(INPUT_BONUS_NUMBER_MESSAGE);
        try {
            return new LottoNumber(inputNumberValue());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return inputBonusNumber();
        }
    }

    private static int inputNumberValue() {
        try {
            return Integer.parseInt(inputValue());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUMBER_FORMAT_ERROR);
        }
    }

    private static String inputValue() {
        return Console.readLine();
    }
}
