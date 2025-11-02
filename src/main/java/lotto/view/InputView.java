package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.service.LottoIssuer;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    private static final String INPUT_PURCHASE_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_NUMBERS_MESSAGE = "\n당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER_MESSAGE = "\n보너스 번호를 입력해 주세요.";
    private static final String NUMBER_REGEX = "\\d+";
    private static final String COMMA_DELIMITER = ",";

    public long readPurchaseAmount() {
        System.out.println(INPUT_PURCHASE_AMOUNT_MESSAGE);
        String input = Console.readLine();
        validatePurchaseAmount(input);
        return Long.parseLong(input);
    }

    private void validatePurchaseAmount(String input) {
        if (!input.matches(NUMBER_REGEX)) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자로만 입력해야 합니다.");
        }
        long amount = Long.parseLong(input);
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0보다 커야 합니다.");
        }
        if (amount % LottoIssuer.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public Lotto readWinningNumbers() {
        System.out.println(INPUT_WINNING_NUMBERS_MESSAGE);
        String input = Console.readLine();
        List<Integer> numbers = parseWinningNumbers(input);
        // Lotto 생성자가 6개, 중복, 범위 검증을 수행
        return new Lotto(numbers);
    }

    private List<Integer> parseWinningNumbers(String input) {
        String[] parts = input.split(COMMA_DELIMITER);
        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            String trimmedPart = part.trim();
            validateNumeric(trimmedPart);
            numbers.add(Integer.parseInt(trimmedPart));
        }
        return numbers;
    }

    public int readBonusNumber() {
        System.out.println(INPUT_BONUS_NUMBER_MESSAGE);
        String input = Console.readLine().trim();
        validateNumeric(input);
        // 범위 검증은 WinningLotto에서 수행
        return Integer.parseInt(input);
    }

    private void validateNumeric(String input) {
        if (!input.matches(NUMBER_REGEX)) {
            throw new IllegalArgumentException("[ERROR] 번호는 숫자로만 입력해야 합니다.");
        }
    }
}
