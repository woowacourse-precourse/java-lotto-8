package lotto;

import camp.nextstep.edu.missionutils.Console;

/**
 * 사용자 입력을 담당하는 클래스
 * - 구입 금액, 당첨 번호, 보너스 번호를 입력받음.
 * - 입력값의 형식 및 유효성 검증 포함
 */
public class InputView {

    private static final String ERROR_PREFIX = "[ERROR]";

    /**
     * 구입 금액을 입력받고 1,000원 단위인지 검증한다.
     */
    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        try {
            String input = Console.readLine().trim();
            int amount = Integer.parseInt(input);
            if (amount % 1000 != 0) {
                throw new IllegalArgumentException(ERROR_PREFIX + " 구입금액은 1,000원 단위여야 합니다.");
            }
            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 유효한 숫자를 입력해주세요.");
        }
    }

    /**
     * 당첨 번호를 입력받는다. (쉼표로 구분된 문자열)
     */
    public static String readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine().trim();
    }

    /**
     * 보너스 번호를 입력받는다.
     */
    public static int readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        try {
            return Integer.parseInt(Console.readLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 유효한 숫자를 입력해주세요.");
        }
    }
}