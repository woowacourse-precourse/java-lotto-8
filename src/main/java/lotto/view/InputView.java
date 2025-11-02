package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto; // Lotto 임포트

import java.util.ArrayList; // ArrayList 임포트
import java.util.List; // List 임포트

public class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            String input = Console.readLine();
            try {
                validateNumeric(input);
                int purchaseAmount = Integer.parseInt(input);
                validateAmountUnit(purchaseAmount);
                System.out.println(); // 구입금액 입력 후 한 줄 띄움
                return purchaseAmount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * 당첨 번호를 입력받습니다.
     */
    public Lotto readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        while (true) {
            String input = Console.readLine();
            try {
                List<Integer> numbers = parseWinningNumbers(input);
                return new Lotto(numbers); // 1단계에서 만든 Lotto 클래스의 유효성 검증 재활용
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 당첨 번호 파싱 및 쉼표(,) 기준 검증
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

    /**
     * 보너스 번호를 입력받습니다.
     */
    public int readBonusNumber() {
        System.out.println(); // 당첨 번호 입력 후 한 줄 띄움
        System.out.println("보너스 번호를 입력해 주세요.");
        while (true) {
            String input = Console.readLine();
            try {
                validateNumeric(input); // 2단계에서 만든 숫자 검증 재활용
                System.out.println(); // 보너스 번호 입력 후 한 줄 띄움
                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 1. 숫자인지 검증 (private -> public 또는 default로 변경 필요 시 수정)
    private void validateNumeric(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    // 2. 1,000원 단위인지 검증
    private void validateAmountUnit(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}