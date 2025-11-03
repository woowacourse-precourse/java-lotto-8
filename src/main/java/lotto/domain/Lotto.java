package lotto.domain;

import java.util.Collections;
import java.util.List;
import lotto.util.ValidationUtils;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        ValidationUtils.validateWinningNumbers(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int countMatch(List<Integer> lotto){
        int count = 0;
        for(Integer n : numbers){
            if(lotto.contains(n)){
                count++;
            }
        }
        return count;
    }

}
