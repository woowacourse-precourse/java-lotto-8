package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.constants.ErrorMessages;

public class InputView {
  public String readMoney() {
    String input = Console.readLine();
    validateMoney(input);

    return input;
  }

  public String readWinningNumbers() {
    String input = Console.readLine();
    validateWinningNumbers(input);

    return input;
  }

  public String readBonusNumber() {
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
      throw new IllegalArgumentException(ErrorMessages.EMPTY_INPUT);
    }
  }
}
