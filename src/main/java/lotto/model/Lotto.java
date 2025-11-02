package lotto.model;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers; //불변 속성

    public Lotto(List<Integer> numbers) {//생성자?
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        //중복 제거
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
}
