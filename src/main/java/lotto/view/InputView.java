package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoRule;

public class InputView {

    private InputView() {
        throw new AssertionError("[ERROR] InputView는 인스턴스화 할 수 없습니다.");
    }

    public static int inputMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        validateAmount(input);
        return Integer.parseInt(input);
    }

    private static void validateAmount(String input) {
        validateEmpty(input);
        validateInteger(input);
        int money;
        try {
            money = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력 가능한 최대 금액(약 21억)을 초과했습니다.");
        }
        if (money < 1000 || money > 2_000_000_000) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원부터 20억까지 가능합니다.");
        }
        if (money % LottoRule.ONE_LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위로 가능합니다.");
        }
    }

    private static void validateEmpty(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액 입력이 비어있습니다.");
        }
    }

    private static void validateInteger(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자만 입력할 수 있습니다.");
        }
    }

    public static Lotto inputWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();

        validateWinningInput(input);
        List<Integer> eachNumbers = splitWinningNumbers(input);

        return new Lotto(eachNumbers);
    }

    private static void validateWinningInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 입력이 비어있습니다.");
        }
        if (!input.matches("[0-9,\\s]+")) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자와 쉼표(,)로만 구성되어야 합니다.");
        }
    }

    private static List<Integer> splitWinningNumbers(String input) {
        List<String> numbers = Arrays.stream(input.split(","))
                .map(String::strip)
                .filter(s -> !s.isBlank())
                .collect(Collectors.toList());

        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개의 숫자로 입력해야 합니다.");
        }

        return numbers.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public static BonusNumber inputBonusNumber(Lotto winningNumbers) {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = validateBonusNumber(Console.readLine());
        int bonusNum = Integer.parseInt(input);
        return new BonusNumber(bonusNum, winningNumbers);
    }

    private static String validateBonusNumber(String input) {
        if (input == null || !input.strip().matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
        return input;
    }
}
