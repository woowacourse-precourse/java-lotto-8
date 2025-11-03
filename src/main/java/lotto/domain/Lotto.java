package lotto.domain;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateSize(numbers);
        this.numbers = numbers;
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConfig.SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 " + LottoConfig.SIZE + "개여야 합니다.");
        }
    }
}
