package lotto.domain;

import java.util.List;

public class Lotto {
    private final List<Integer> number;

    public Lotto(List<Integer> number) {
        validate(number);
        this.number = number.stream()
                .sorted()
                .toList();
    }

    private void validate(List<Integer> number) {
        if (number.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public List<Integer> getNum() {
        return number;
    }

    // TODO: 추가 기능 구현
}
