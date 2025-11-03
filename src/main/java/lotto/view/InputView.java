package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List; // import
import lotto.Lotto; // import
import lotto.validator.InputValidator;

public class InputView {

    private final InputValidator validator;

    public InputView() {
        this.validator = new InputValidator();
    }
    // ... (readPurchaseAmount) ...
    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return validator.validatePurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Lotto readWinningLotto() {
        System.out.println(); // 실행 결과 예시에 따라 한 줄 띄움
        System.out.println("당첨 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                List<Integer> numbers = validator.validateWinningNumbers(input);
                return new Lotto(numbers); // Lotto 생성자에서 6개, 범위, 중복 검증
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int readBonusNumber(Lotto winningLotto) {
        System.out.println(); // 실행 결과 예시에 따라 한 줄 띄움
        System.out.println("보너스 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return validator.validateBonusNumber(input, winningLotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}