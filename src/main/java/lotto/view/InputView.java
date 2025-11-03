package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.LottoStore;

public class InputView {

    private static final String PROMPT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String PROMPT_WINNING_NUMBERS = "\n당첨 번호를 입력해 주세요.";
    private static final String PROMPT_BONUS_NUMBER = "\n보너스 번호를 입력해 주세요.";

    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String ERROR_INVALID_AMOUNT_UNIT =
            ERROR_PREFIX + "구입 금액은 " + LottoStore.LOTTO_PRICE + "원 단위의 양수여야 합니다.";
    private static final String ERROR_NOT_NUMBER = ERROR_PREFIX + "숫자여야 합니다.";
    private static final String ERROR_NOT_NUMBER_IN_LIST = ERROR_PREFIX + "당첨 번호는 숫자를 포함해야 합니다.";
    private static final String ERROR_WINNING_NUMBER_SEPARATOR = ",";


    public int getPurchaseAmount() {
        System.out.println(PROMPT_PURCHASE_AMOUNT);
        while (true) {
            try {
                String input = Console.readLine();
                validatePurchaseAmount(input);
                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validatePurchaseAmount(String input) {
        try {
            int amount = Integer.parseInt(input);
            if (amount <= 0 || amount % LottoStore.LOTTO_PRICE != 0) {
                throw new IllegalArgumentException(ERROR_INVALID_AMOUNT_UNIT);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_NUMBER);
        }
    }

    public List<Integer> getWinningNumbers() {
        System.out.println(PROMPT_WINNING_NUMBERS);
        while (true) {
            try {
                String input = Console.readLine();
                return parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> parseWinningNumbers(String input) {
        String[] parts = input.split(ERROR_WINNING_NUMBER_SEPARATOR);
        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            try {
                numbers.add(Integer.parseInt(part.trim()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(ERROR_NOT_NUMBER_IN_LIST);
            }
        }

        return numbers;
    }

    public int getBonusNumber() {
        System.out.println(PROMPT_BONUS_NUMBER);
        while (true) {
            try {
                String input = Console.readLine();
                return parseBonusNumber(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int parseBonusNumber(String input) {
        try {
            int number = Integer.parseInt(input.trim());
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_NUMBER);
        }
    }
}