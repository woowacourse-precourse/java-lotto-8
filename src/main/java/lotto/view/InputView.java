package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

  public int inputPurchaseAmount() {
    try {
      System.out.println("구입금액을 입력해 주세요.");
      return Integer.parseInt(Console.readLine().trim());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 숫자여야 합니다.");
    }
  }

  public List<Integer> inputWinningNumbers() {
    try {
      System.out.println("당첨 번호를 입력해 주세요.");
      String winningNumbers = Console.readLine();
      return Arrays.stream(winningNumbers.split(","))
          .map(String::trim)
          .map(Integer::parseInt)
          .collect(Collectors.toList());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
    }
  }

  public int inputBonusNumber() {
    try {
      System.out.println("보너스 번호를 입력해 주세요.");
      return Integer.parseInt(Console.readLine().trim());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
    }
  }
}
