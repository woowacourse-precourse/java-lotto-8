package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class InputView {
    // [기능 목록 1-1] 콘솔로부터 로또 구입 금액을 입력받고 검증하는 역할
    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return InputValidator.validatePurchaseAmount(input);
    }

    // [기능 목록 1-2] 콘솔로부터 당첨 번호를 입력받고 검증하는 역할
    public List<Integer> readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        return InputValidator.validateWinningNumbers(input);
    }

    // [기능 1-3] 보너스번호 입력받고 검증
    public int readBonusNumber(List<Integer> winningNumbers) {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        return InputValidator.validateBonusNumber(input, winningNumbers);
    }
}
