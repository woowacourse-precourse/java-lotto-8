package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {

        Set<Integer> tempSet = new HashSet<>(numbers);
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        if (tempSet.size() !=6 ) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    public void bonusNumberValidation(Integer bonusNumber) {
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스번호가 중복됩니다.");
        }
    }

    public Prize matchToWinnerNumber(Lotto winnerNumber, Integer bonusNumber) {

        int sameCount = 0;
        boolean sameWithBonus = false;

        for (Integer number : numbers) {
            if (winnerNumber.numbers.contains(number)) {
                sameCount++;
            }
            if (number.equals(bonusNumber)) {
                sameWithBonus = true;
                sameCount++;
            }
        }

        if (sameCount == 6) {
            return Prize.SAME_SIX;
        }
        if (sameCount == 5 && sameWithBonus) {
            return Prize.SAME_FIVE_CONTAIN_BONUS;
        }
        if (sameCount == 5) {
            return Prize.SAME_FIVE;
        }
        if (sameCount == 4) {
            return Prize.SAME_FOUR;
        }
        if (sameCount == 3) {
            return Prize.SAME_THREE;
        }

        return Prize.LOSE;
    }
    public void print() {
        System.out.println(numbers);
    }
}
