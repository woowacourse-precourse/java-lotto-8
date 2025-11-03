package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.*;
import java.util.stream.Collectors;

public class InputView {
    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine().trim();
                int amount = Integer.parseInt(input);

                if (amount <= 0) {
                    throw new IllegalArgumentException("[ERROR] 구입 금액은 0보다 커야 합니다.");
                }
                if (amount % 1000 != 0) {
                    throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
                }
                return amount;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자를 입력해야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요. (쉼표로 구분)");
        while (true) {
            try {
                String input = Console.readLine().trim();
                String[] parts = input.split(",");
                if (parts.length != 6) {
                    throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
                }

                List<Integer> numbers = Arrays.stream(parts)
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());

                // 범위 체크
                for (int n : numbers) {
                    if (n < 1 || n > 45) {
                        throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 사이여야 합니다.");
                    }
                }

                // 중복 체크
                Set<Integer> set = new HashSet<>(numbers);
                if (set.size() != 6) {
                    throw new IllegalArgumentException("[ERROR] 중복된 번호가 있습니다.");
                }

                return numbers;

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력해야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static int readBonusNumber(List<Integer> winningNumbers) {
        System.out.println("보너스 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine().trim();
                int bonus = Integer.parseInt(input);

                if (bonus < 1 || bonus > 45) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 사이여야 합니다.");
                }

                if (winningNumbers.contains(bonus)) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
                }

                return bonus;

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력해야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
