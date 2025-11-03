package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

public class Lotto {
  private final List<Integer> numbers;

  public Lotto(List<Integer> numbers) {
      validate(numbers);
      this.numbers = numbers;
  }

  private void validate(List<Integer> numbers) {
      if (numbers.size() != 6) {
          throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
      }
  }

  public static Lotto generate(){
    List<Integer> list = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
    Collections.sort(list);
    return new Lotto(list);
  }

  public List<Integer> numbersPrint(){
    return numbers;
  }
}
