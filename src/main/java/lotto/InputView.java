package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

/**
 * 사용자로부터 입력을 받는 클래스
 */
public class InputView {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_PROMPT = "\n당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "\n보너스 번호를 입력해 주세요.";

    private final InputValidator validator;

    public InputView() {
        this.validator = new InputValidator();
    }

    /**
     * 로또 구입 금액을 입력받는다.
     *
     * @return 검증된 구입 금액
     */
    public int readPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_PROMPT);
        while (true) {
            try {
                return validator.validatePurchaseAmount(Console.readLine());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * 당첨 번호를 입력받는다.
     *
     * @return 검증된 당첨 번호 리스트
     */
    public List<Integer> readWinningNumbers() {
        System.out.println(WINNING_NUMBERS_PROMPT);
        while (true) {
            try {
                return validator.validateWinningNumbers(Console.readLine());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * 보너스 번호를 입력받는다.
     *
     * @param winningNumbers 당첨 번호 리스트
     * @return 검증된 보너스 번호
     */
    public int readBonusNumber(List<Integer> winningNumbers) {
        System.out.println(BONUS_NUMBER_PROMPT);
        while (true) {
            try {
                return validator.validateBonusNumber(Console.readLine(), winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}