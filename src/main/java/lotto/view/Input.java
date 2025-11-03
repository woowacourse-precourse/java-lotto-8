package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.model.Amount;
import lotto.model.Lotto;

/**
 * Console API를 이용해 로또 애플리케이션에 필요한 모든 사용자 입력을 받습니다.
 * <p>
 * 이 클래스의 모든 읽기 메서드는 유효한 값이 입력될 때까지 사용자에게 재입력을 요청하는 로직을 포함합니다.
 */
public class Input {

    /**
     * 사용자로부터 구입금액을 입력받아 {@link Amount} 객체를 반환합니다.
     * <p>
     * 숫자가 아니거나, {@link Amount}의 유효성 검증에
     * 실패하면 [ERROR] 메시지를 출력하고 재입력을 요청합니다.
     *
     * @return 유효성 검증이 완료된 {@link Amount} 객체.
     */
    public Amount readPurchaseAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String purchaseAmountInput = Console.readLine();

                int amount = Integer.parseInt(purchaseAmountInput);

                return new Amount(amount);

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 구입금액은 숫자를 입력해야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * 사용자로부터 당첨 번호 6개를 입력받아 {@link Lotto} 객체를 반환합니다.
     * <p>
     * 숫자가 아니거나, {@link Lotto}의 유효성 검증에
     * 실패하면 [ERROR] 메시지를 출력하고 재입력을 요청합니다.
     *
     * @return 유효성 검증이 완료된 {@link Lotto} 객체.
     */
    public Lotto readWinningNumber() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String winningNumbersInput = Console.readLine();

                List<Integer> winningNumbers = Arrays.stream(winningNumbersInput.split(","))
                        .map(Integer::parseInt)
                        .toList();

                return new Lotto(winningNumbers);

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 로또 번호는 숫자여야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * 사용자로부터 보너스 번호 1개를 입력받아 정수값으로 반환합니다.
     * <p>
     * 숫자가 아닌 값이 입력되면 [ERROR] 메시지를 출력하고 재입력을 요청합니다.
     *
     * @return 정수로 변환된 보너스 번호.
     */
    public int readBonusNumber() {
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                String bonusNumberInput = Console.readLine();

                return Integer.parseInt(bonusNumberInput);

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 보너스 번호는 숫자여야 합니다.");
            }
        }
    }
}
