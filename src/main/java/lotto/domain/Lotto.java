package lotto.domain;

import java.util.List;
import java.util.stream.Collectors;

public class Lotto {

  private final List<Integer> numbers;

  public Lotto(List<Integer> numbers) {
    validate(numbers);

    // 오름차순 정렬
    this.numbers = numbers.stream()
        .sorted()
        .collect(Collectors.toList());
  }

  private void validate(List<Integer> numbers) {
    if (numbers.size() != 6) {
      throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    // 1~45 범위 검증
    boolean isValidRange = numbers.stream().allMatch(number -> number >= 1 && number <= 45);
    if (!isValidRange) {
      throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    // 중복 검증
    long uniqueCount = numbers.stream().distinct().count();
    if (uniqueCount != 6) {
      throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
    }
  }

  public List<Integer> getNumbers() {
    return numbers;
  }
}
