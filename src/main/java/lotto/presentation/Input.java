package lotto.presentation;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.Lotto;
import lotto.domain.WinningNumbers;

public class Input {

    private static final int WINNING_NUMBER_COUNT = 6;

    public static long inputAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        try {
            long amount = Long.parseLong(Console.readLine());

            if (amount < 0) {
                throw new IllegalArgumentException("[ERROR] 구입금액은 0보다 커야 합니다.");
            }

            if (amount % 1000 != 0) {
                throw new IllegalArgumentException("[ERROR] 구입금액은 1000원 단위여야 합니다.");
            }

            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력값은 숫자여야 합니다.");
        }
    }

    public static WinningNumbers inputWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        try {
            String[] inputs = Console.readLine().split(",");

            // 입력 개수 검증
            if (inputs.length != WINNING_NUMBER_COUNT) {
                throw new IllegalArgumentException(
                        String.format("[ERROR] 당첨 번호는 %d개여야 합니다.", WINNING_NUMBER_COUNT)
                );
            }

            // 문자열 → 숫자 변환
            int[] winningNumbers = new int[WINNING_NUMBER_COUNT];
            for (int i = 0; i < WINNING_NUMBER_COUNT; i++) {
                winningNumbers[i] = Integer.parseInt(inputs[i].trim());
            }

            // Lotto 객체 생성 (List<Integer>로 변환)
            List<Integer> numbers = Arrays.stream(winningNumbers)
                    .boxed()
                    .toList();

            System.out.println("\n보너스 번호를 입력해 주세요.");
            int bonusNumber = Integer.parseInt(Console.readLine().trim());

            return new WinningNumbers(new Lotto(numbers), bonusNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력값은 숫자여야 합니다.");
        }
    }
}
