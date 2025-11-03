package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class InputHandler {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_PROMPT = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "보너스 번호를 입력해 주세요.";

    public PurchaseAmount readPurchaseAmount() {
        try {
            System.out.println(PURCHASE_AMOUNT_PROMPT);
            String input = Console.readLine();
            int amount = InputValidator.parsePurchaseAmount(input);
            return new PurchaseAmount(amount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return readPurchaseAmount();
        }
    }

    public Lotto readWinningNumbers() {
        try {
            System.out.println(WINNING_NUMBERS_PROMPT);
            String input = Console.readLine();
            return parseLottoNumbers(input);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return readWinningNumbers();
        }
    }

    public int readBonusNumber(Lotto winningLotto) {
        try {
            System.out.println(BONUS_NUMBER_PROMPT);
            String input = Console.readLine();
            int bonusNumber = InputValidator.parseBonusNumber(input);
            InputValidator.validateBonusNumber(bonusNumber, winningLotto);
            return bonusNumber;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return readBonusNumber(winningLotto);
        }
    }

    private Lotto parseLottoNumbers(String input) {
        String[] parts = input.split(",");
        return createLottoFromStrings(parts);
    }

    private Lotto createLottoFromStrings(String[] parts) {
        if (parts.length != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        List<Integer> numbers = parseNumbers(parts);
        return new Lotto(numbers);
    }

    private List<Integer> parseNumbers(String[] parts) {
        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            numbers.add(parseNumber(part.trim()));
        }
        return numbers;
    }

    private int parseNumber(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다.");
        }
    }
}
