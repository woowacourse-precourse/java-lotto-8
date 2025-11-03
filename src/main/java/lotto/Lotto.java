package lotto;

import lotto.model.Prize;

import java.util.Collections;
import java.util.List;

import static lotto.model.Prize.*;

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
        for (int i = 1; i < 46; i++) {
            if(Collections.frequency(numbers, i) > 1) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되지 않아야 합니다.");
            }
        }
    }

    public void checkBonusNumber(int bonusNumber) {
        if(this.numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 로또 번호와 중복되지 않아야 합니다.");
        }
    }
    public void printLottoNumbers() {
        System.out.println(this.numbers);
    }

    public Prize compare(Lotto otherLotto, int bonusNumber) {
        long count = this.numbers.stream()
                                .filter(otherLotto.numbers::contains)
                                .count();

        if(count == 5 && otherLotto.numbers.contains(bonusNumber))
            count = 7;

        if(count == 6) return FIRST;
        if(count == 7) return SECOND;
        if(count == 5) return THIRD;
        if(count == 4) return FOURTH;
        if(count == 3) return FIFTH;

        return FAIL;
    }
}
