package lotto.valid;

import java.util.*;

public class InputValid {
  private final List<Integer> choiceNumbers = new ArrayList<>();

  public void buyExceptionCheck(String input) {
    if (!input.matches("\\d+"))
      throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자만 입력해야 합니다.");
    int money = Integer.parseInt(input);
    if (money < 1000)
      throw new IllegalArgumentException("[ERROR] 입력값은 1000 이상이어야 합니다.");
    if (money % 1000 != 0)
      throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
  }

  public void choiceNumberCheck(String input) {
    List<Integer> numbers = parseNumbers(input, 6, "[ERROR] 당첨 번호는 6개여야 합니다.");
    duplicationCheck(numbers);
    choiceNumbers.clear();
    choiceNumbers.addAll(numbers);
  }

  public int bonusNumberCheck(String input) {
    int bonus = parseSingleNumber(input, "[ERROR] 보너스 번호는 숫자만 입력해야 합니다.");
    if (choiceNumbers.contains(bonus))
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    choiceNumbers.add(bonus);
    return bonus;
  }

  private List<Integer> parseNumbers(String input, int expectedSize, String sizeErrorMsg) {
    if (input == null || input.isBlank())
      throw new IllegalArgumentException("[ERROR] 번호를 입력해야 합니다.");
    String[] tokens = input.split(",");
    if (tokens.length != expectedSize)
      throw new IllegalArgumentException(sizeErrorMsg);

    List<Integer> result = new ArrayList<>();
    for (String token : tokens) result.add(parseSingleNumber(token.trim(), "[ERROR] 당첨 번호는 숫자만 입력해야 합니다."));
    rangeCheck(result);
    return result;
  }

  private int parseSingleNumber(String input, String errorMsg) {
    if (!input.matches("\\d+"))
      throw new IllegalArgumentException(errorMsg);
    int num = Integer.parseInt(input);
    if (num < 1 || num > 45)
      throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
    return num;
  }

  private void duplicationCheck(List<Integer> numbers) {
    if (new HashSet<>(numbers).size() != numbers.size())
      throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
  }

  private void rangeCheck(List<Integer> numbers) {
    for (int n : numbers)
      if (n < 1 || n > 45)
        throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
  }

  public List<Integer> getChoiceNumbers(){
    return choiceNumbers;
  }
}
