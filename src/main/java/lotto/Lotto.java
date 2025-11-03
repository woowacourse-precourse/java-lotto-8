package lotto;

import java.util.List;

//필드 추가 불가능!
public class Lotto {
    private final List<Integer> numbers; //로또 번호

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
    private void result(){ // 숫자 결과 출력

    }
}
