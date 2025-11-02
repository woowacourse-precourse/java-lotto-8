package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    private static final String DELIMITER = ",";
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_PROMPT = "\n당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "\n보너스 번호를 입력해 주세요.";
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    public int readPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_PROMPT);
        String input = Console.readLine();
        return parseInteger(input);
    }

    public List<Integer> readWinningNumbers() {
        System.out.println(WINNING_NUMBERS_PROMPT);
        String input = Console.readLine();
        return parseWinningNumbers(input);
    }

    public int readBonusNumber() {
        System.out.println(BONUS_NUMBER_PROMPT);
        String input = Console.readLine();
        int bonusNumber = parseInteger(input);
        validateBonusNumberRange(bonusNumber);
        return bonusNumber;
    }

    private int parseInteger(String input) {
        validateNotEmpty(input);
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private List<Integer> parseWinningNumbers(String input) {
        validateNotEmpty(input);
        String[] tokens = input.split(DELIMITER, -1);
        List<Integer> numbers = Arrays.stream(tokens)
                .map(String::trim)
                .map(this::parseNumber)
                .collect(Collectors.toList());
        validateLottoNumbers(numbers);
        return numbers;
    }

    private void validateLottoNumbers(List<Integer> numbers) {
        new Lotto(numbers);
    }

    private void validateBonusNumberRange(int bonusNumber) {
        if (bonusNumber < MIN_LOTTO_NUMBER || bonusNumber > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private int parseNumber(String token) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    private void validateNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 입력값이 비어있습니다.");
        }
    }
}
