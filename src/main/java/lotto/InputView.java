package lotto;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
  public String readMoney() {
    System.out.println("구입금액을 입력해 주세요.");
    String input = Console.readLine();
    validateMoney(input);

    return input;
  }

  public String readWinningNumbers() {
    System.out.println("당첨 번호를 입력해 주세요.");
    String input = Console.readLine();
    validateWinningNumbers(input);

    return input;
  }

  public String readBonusNumber() {
    System.out.println("보너스 번호를 입력해 주세요.");
    String input = Console.readLine();
    validateBonusNumber(input);

    return input;
  }

  private void validateWinningNumbers(String input) {
    checkInvalidInput(input);
  }

  private void validateBonusNumber(String input) {
    checkInvalidInput(input);
  }

  private void validateMoney(String input) {
    checkInvalidInput(input);
  }

  private void checkInvalidInput(String input) {
    if (input.isBlank()) {
      throw new IllegalArgumentException("[ERROR] 빈 값을 입력할 수 없습니다.");
    }
  }
}
