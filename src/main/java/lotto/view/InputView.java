package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;

import java.util.Arrays;
import java.util.List;

public class InputView {

    public int inputLottoMoney() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine().trim();

                int money = Integer.parseInt(input);

                if (money < 1000 || money % 1000 != 0) {
                    throw new IllegalArgumentException("구입금액은 1,000원 단위여야 합니다.");
                }

                return money; // 유효하면 반환
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    public Lotto inputWinningNumbers() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                List<Integer> numbers = Arrays.stream(Console.readLine().split(","))
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .toList();

                if (numbers.size() != 6) {
                    throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
                }

                if (numbers.stream().distinct().count() != 6) {
                    throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
                }

                boolean outOfRange = numbers.stream().anyMatch(n -> n < 1 || n > 45);
                if (outOfRange) {
                    throw new IllegalArgumentException("로또 번호는 1부터 45 사이의 숫자여야 합니다.");
                }

                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    public int inputBonusNumber(Lotto winningLotto) {
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                int bonusNumber = Integer.parseInt(Console.readLine().trim());

                if (bonusNumber < 1 || bonusNumber > 45) {
                    throw new IllegalArgumentException("보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
                }

                if (winningLotto.getNumbers().contains(bonusNumber)) {
                    throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
                }

                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

}
