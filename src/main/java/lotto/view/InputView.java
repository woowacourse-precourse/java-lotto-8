package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class InputView {
    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        int amount = validatePurchaseAmount(input);
        return amount;
    }

    public static Set<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요. (예:1,2,3,4,5,6)");
        String input = Console.readLine();
        return validateWinningNumbers(input);
    }

    public static int readBonusNumber(Set<Integer> wins) {
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        return validateBonusNumber(input, wins);
    }

    // 검증 (잘못된 경우 자기 자신을 재호출)
    private static int validatePurchaseAmount(String input) {
        if (input == null || input.isBlank()) {
            System.out.println("[ERROR] 금액은 비워둘 수 없습니다.");
            return readPurchaseAmount();
        }

        if (!isNumeric(input)) {
            System.out.println("[ERROR] 금액은 숫자여야 합니다.");
            return readPurchaseAmount();
        }

        int amount = Integer.parseInt(input.trim());
        if (amount < 1000 || amount % 1000 != 0) {
            System.out.println("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
            return readPurchaseAmount();
        }

        return amount;
    }

    private static Set<Integer> validateWinningNumbers(String input) {
        if (input == null || input.isBlank()) {
            System.out.println("[ERROR] 입력값이 비어 있습니다.");
            return readWinningNumbers();
        }

        Set<Integer> set = Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(InputView::isNumeric)
                .map(Integer::parseInt)
                .collect(Collectors.toSet());

        if (set.size() != 6 || set.stream().anyMatch(n -> n < 1 || n > 45)) {
            System.out.println("[ERROR] 당첨 번호는 1~45 사이의 서로 다른 6개여야 합니다.");
            return readWinningNumbers();
        }

        return set;
    }

    private static int validateBonusNumber(String input, Set<Integer> wins) {
        if (input == null || input.isBlank() || !isNumeric(input)) {
            System.out.println("[ERROR] 보너스 번호는 숫자여야 합니다.");
            return readBonusNumber(wins);
        }

        int bonus = Integer.parseInt(input.trim());
        if (bonus < 1 || bonus > 45 || wins.contains(bonus)) {
            System.out.println("[ERROR] 보너스 번호는 1~45 범위이며 당첨 번호와 중복될 수 없습니다.");
            return readBonusNumber(wins);
        }

        return bonus;
    }

    // 헬퍼 메소드

    private static boolean isNumeric(String s) {
        if (s == null || s.isBlank()) return false;
        for (char c : s.trim().toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }

        return true;
    }
}
