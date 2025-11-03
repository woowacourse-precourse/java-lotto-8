package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.WinningNumbers;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class InputView {
    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String line = Console.readLine();
        if (!line.matches("^[1-9][0-9]*$")) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        }
        return Integer.parseInt(line);
    }

    public static WinningNumbers readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String line = Console.readLine();
        if (!line.matches("^([1-9][0-9]?)(,([1-9][0-9]?)){5}$")) {
            throw new IllegalArgumentException("[ERROR] 쉼표(,)로 구분된 6개 숫자를 입력해 주세요.");
        }
        Set<Integer> numbers = Arrays.stream(line.split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toSet());
        return WinningNumbers.of(new HashSet<>(numbers));
    }

    public static int readBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String line = Console.readLine();
        if (!line.matches("[1-9][0-9]?$")) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        }
        return Integer.parseInt(line);
    }
}
