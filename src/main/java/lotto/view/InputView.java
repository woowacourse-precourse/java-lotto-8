package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            String input = Console.readLine();
            try {
                validateNumeric(input, "[ERROR] 구입 금액은 숫자여야 합니다.");
                int purchaseAmount = Integer.parseInt(input);
                validateAmountUnit(purchaseAmount);
                // System.out.println(); // <-- 5단계에서 잘못 추가된 이 줄을 제거!
                return purchaseAmount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Lotto readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        while (true) {
            String input = Console.readLine();
            try {
                List<Integer> numbers = parseWinningNumbers(input);
                System.out.println(); // 2. 당첨 번호 입력 후 한 줄 띄움 (유지)
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> parseWinningNumbers(String input) {
        if (!input.matches("(\\d{1,2},)+\\d{1,2}")) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 쉼표(,)로 구분된 숫자여야 합니다.");
        }

        String[] parts = input.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            try {
                numbers.add(Integer.parseInt(part.trim()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
            }
        }
        return numbers;
    }

    public int readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        while (true) {
            String input = Console.readLine();
            try {
                validateNumeric(input, "[ERROR] 보너스 번호는 숫자여야 합니다.");
                int bonusNumber = Integer.parseInt(input);
                System.out.println(); // 3. 보너스 번호 입력 후 한 줄 띄움 (유지)
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateNumeric(String input, String errorMessage) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private void validateAmountUnit(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}