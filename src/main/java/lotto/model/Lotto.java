package lotto.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
        Collections.sort(numbers);
    }

    public List<Integer> getNumbers() {
        return this.numbers;
    }

    //예외 총 처리
    private void validate(List<Integer> numbers) {
        validateLottoSize(numbers);
        validateNumbersOverlap(numbers);
        validateNumbersSize(numbers);
    }

    //로또 번호의 갯수가 6개인지 확인
    private void validateLottoSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    //로또 번호의 중복이 있는지 확인
    private void validateNumbersOverlap(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>();
        boolean overLapCheck = false;
        for (int i = 0; i < numbers.size(); i++) {
            overLapCheck = set.add(numbers.get(i));
            if (!overLapCheck) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 중복 될 수 없습니다.");
            }
        }
    }

    //로또 범위 예외
    private void validateNumbersSize(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number <= 0 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1 ~ 45 사이의 숫자만 입력 가능합니다");
            }
        }
    }


    @Override
    public String toString() {
        return numbers.toString();
    }
}
