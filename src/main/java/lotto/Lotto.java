package lotto;

import java.util.*;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    // TODO: 추가 기능 구현
    // 1. 번호 유효성 검사 통합
    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (new HashSet<>(numbers).size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    // 2. 일치 개수 계산
    public int countMatch(Lotto other) {
        int count = 0;
        for (int num : numbers) {
            if (other.numbers.contains(num)) count++;
        }
        return count;
    }

    // 3. 특정 번호 포함 여부
    public boolean contains(int number) {
        return numbers.contains(number);
    }

    // 4. 정렬된 번호 반환
    public List<Integer> getNumbers() {
        List<Integer> sorted = new ArrayList<>(numbers);
        Collections.sort(sorted);
        return Collections.unmodifiableList(sorted);
    }

    // 5. 보너스 번호 검증 (WinningLotto에서 호출 가능)
    public static void validateNumberRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 번호는 1부터 45 사이여야 합니다.");
        }
    }

}
