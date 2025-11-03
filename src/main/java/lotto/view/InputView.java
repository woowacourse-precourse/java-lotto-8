package lotto.view;

import camp.nextstep.edu.missionutils.Console;

/**
 * [기능 목록 1-1]
 * 콘솔로부터 로또 구입 금액을 입력받고 검증하는 역할
 */
public class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return InputValidator.validatePurchaseAmount(input);
    }
}
