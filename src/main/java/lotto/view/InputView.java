package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.WinningNumbers;
import lotto.util.Validators;

public final class InputView {
    private InputView() {}

    public static int readPurchaseAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String line = Console.readLine().trim();
                int amount = Integer.parseInt(line);
                Validators.validateAmount(amount);
                System.out.println();
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("[ERROR] 올바른 숫자를 입력해 주세요.");
            }
        }
    }

    public static WinningNumbers readWinningNumbers() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String line = Console.readLine().trim();
                List<Integer> nums = Arrays.stream(line.split(","))
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());
                System.out.println();
                return new WinningNumbers(nums);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("[ERROR] 쉼표로 구분된 숫자 6개를 입력해 주세요.");
            }
        }
    }

    public static int readBonusNumber(WinningNumbers winning) {
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                String line = Console.readLine().trim();
                int bonus = Integer.parseInt(line);
                Validators.validateNumberRange(bonus);
                if (winning.contains(bonus)) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
                }
                System.out.println();
                return bonus;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("[ERROR] 올바른 숫자를 입력해 주세요.");
            }
        }
    }
}
