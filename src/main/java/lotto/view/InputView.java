package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class InputView {
  private static final int WINNING_NUMBER_COUNT = 6;
  private static final int MIN_NUMBER = 1;
  private static final int MAX_NUMBER = 45;

  public static int readPurchaseAmount() {
    System.out.println("구입금액을 입력해 주세요.");
    String input = Console.readLine();
    return parsePurchaseAmount(input);
  }

  public static List<Integer> readWinningNumbers() {
    System.out.println("당첨 번호를 입력해 주세요.");
    String input = Console.readLine();
    return parseWinningNumbers(input);
  }

  public static int readBonusNumber() {
    System.out.println("보너스 번호를 입력해 주세요.");
    String input = Console.readLine();
    return parseBonusNumber(input);
  }

  public static int parsePurchaseAmount(String input) {
    try {
      return Integer.parseInt(input.trim());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
    }
  }

  public static List<Integer> parseWinningNumbers(String input) {
    try {
      List<Integer> numbers = Arrays.stream(input.split(","))
          .map(String::trim)
          .map(Integer::parseInt)
          .collect(Collectors.toList());

      validateWinningNumbers(numbers);
      return numbers;
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
    }
  }

  public static int parseBonusNumber(String input) {
    try {
      return Integer.parseInt(input.trim());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
    }
  }

  private static void validateWinningNumbers(List<Integer> numbers) {
    validateSize(numbers);
    validateRange(numbers);
    validateDuplicate(numbers);
  }

  private static void validateSize(List<Integer> numbers) {
    if (numbers.size() != WINNING_NUMBER_COUNT) {
      throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
    }
  }

  private static void validateRange(List<Integer> numbers) {
    for (int number : numbers) {
      if (number < MIN_NUMBER || number > MAX_NUMBER) {
        throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
      }
    }
  }

  private static void validateDuplicate(List<Integer> numbers) {
    Set<Integer> uniqueNumbers = new HashSet<>(numbers);
    if (uniqueNumbers.size() != numbers.size()) {
      throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
    }
  }
}