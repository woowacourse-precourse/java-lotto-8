package lotto.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        // 유효성 검증 후 정렬된 리스트를 저장
        this.numbers = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
        }

        for (Integer number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    // TODO: 추가 기능 구현 (2단계 이후)

    /**
     * 로또 번호를 출력 형식에 맞게 문자열로 반환합니다.
     * (예: [1, 2, 3, 4, 5, 6])
     */
    @Override
    public String toString() {
        return numbers.toString();
    }

    /**
     * 테스트 및 당첨 비교를 위해 번호 목록을 반환합니다.
     * (캡슐화를 위해 Read-Only 리스트를 반환)
     */
    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }
}