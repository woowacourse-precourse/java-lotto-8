package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.List;

/**
 * 콘솔 입력을 담당한다.
 */
public class InputView {

    private InputView() {
    }

    /**
     * 구매 금액을 입력받아 1,000원 단위를 검증한다.
     */
    public static int purchasePrice() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        int purchaseAmount = parseNumber(input.trim(), "[ERROR] 구입 금액은 숫자여야 합니다.");
        validatePurchaseAmount(purchaseAmount);
        System.out.println();
        return purchaseAmount;
    }

    /**
     * 당첨 번호 6개를 입력받아 로또 인스턴스로 변환한다.
     */
    public static Lotto winningNumbers() {
        List<Integer> numbers = new ArrayList<>();

        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        String[] inputNumbers = input.split(",");

        for (String inputNumber : inputNumbers) {
            numbers.add(parseNumber(inputNumber.trim(), "[ERROR] 당첨 번호는 숫자여야 합니다."));
        }

        System.out.println();
        return new Lotto(numbers);
    }

    /**
     * 보너스 번호를 입력받아 범위를 검증한다.
     */
    public static int bonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        int bonusNumber = parseNumber(input.trim(), "[ERROR] 보너스 번호는 숫자여야 합니다.");
        validateBonusRange(bonusNumber);
        System.out.println();

        return bonusNumber;
    }

    /**
     * 문자열을 숫자로 변환하고 실패 시 지정 메시지의 예외를 던진다.
     */
    private static int parseNumber(String value, String errorMessage) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    /**
     * 구매 금액이 1,000원 이상이며 1,000원 단위인지 확인한다.
     */
    private static void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount < 1_000) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
        }
        if (purchaseAmount % 1_000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    /**
     * 보너스 번호가 1~45 범위인지 확인한다.
     */
    private static void validateBonusRange(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
