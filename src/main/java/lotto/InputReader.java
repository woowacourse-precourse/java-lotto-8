package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputReader {

    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";
    private static final String DELIMITER = ",";

    /**
     * 로또 구입 금액을 입력받아 정수로 반환.
     * 숫자로 변환할 수 없는 경우 IllegalArgumentException을 발생.
     */
    public int readPurchaseAmount() {
        System.out.println(INPUT_PURCHASE_AMOUNT);
        String input = Console.readLine();
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 숫자 형식이어야 합니다.");
        }
    }

    /**
     * 당첨 번호 6개를 쉼표로 구분하여 입력받아 List<Integer>로 반환.
     * 각 번호가 숫자가 아니거나 형식이 잘못된 경우 IllegalArgumentException을 발생.
     */
    public List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println(INPUT_WINNING_NUMBERS);
        String input = Console.readLine();

        try {
            // 쉼표(,)를 기준으로 분리하고, 각 요소를 정수로 변환
            return Arrays.stream(input.split(DELIMITER))
                    .map(String::trim)
                    .map(this::parseNumber)
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            // parseNumber()에서 발생한 예외를 그대로 전달
            throw e;
        }
    }

    /**
     * 보너스 번호 1개를 입력받아 정수로 반환.
     * 숫자로 변환할 수 없는 경우 IllegalArgumentException을 발생.
     */
    public int readBonusNumber() {
        System.out.println();
        System.out.println(INPUT_BONUS_NUMBER);
        String input = Console.readLine();

        return parseNumber(input);
    }

    // private: 문자열을 정수로 변환하며 예외 처리
    private int parseNumber(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + "입력된 번호는 숫자 형식이어야 합니다.");
        }
    }
}