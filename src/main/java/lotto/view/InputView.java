package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.LottoValidator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    private static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";

    private InputView() {
    }

    public static int readPurchaseAmount() {
        System.out.println(INPUT_PURCHASE_AMOUNT);
        String input = Console.readLine().trim();

        LottoValidator.validateNotEmpty(input);
        int amount = LottoValidator.validateInteger(input);
        LottoValidator.validatePurchaseAmount(amount);

        return amount;
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println(INPUT_WINNING_NUMBERS);
        String input = Console.readLine().trim();

        LottoValidator.validateNotEmpty(input);
        List<Integer> numbers = Arrays.stream(input.split(","))
                .map(String::trim)
                .map(LottoValidator::validateInteger)
                .collect(Collectors.toList());
        LottoValidator.validateLottoNumbers(numbers);
        return numbers;
    }

    public static int readBonusNumber(List<Integer> winningNumbers) {
        System.out.println();
        System.out.println(INPUT_BONUS_NUMBER);
        String input = Console.readLine().trim();

        LottoValidator.validateNotEmpty(input);
        int bonus = LottoValidator.validateInteger(input);
        LottoValidator.validateBonusNumber(bonus, winningNumbers);
        return bonus;
    }
}
