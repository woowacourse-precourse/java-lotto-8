package lotto;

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
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        validateDuplicate(numbers);
        validateRange(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int countMatchingNumbers(List<Integer> winningNumber){
        int count = 0;
        for(Integer number : numbers){
            if(winningNumber.contains(number)){
                count++;
            }
        }
        return count;
    }

    public boolean matchBonusNumber(int bonusNumber){
        return numbers.contains(bonusNumber);
    }

    private void validateDuplicate(List<Integer> numbers){
        Set<Integer> setNumbers = new HashSet<>(numbers);
        if(numbers.size() != setNumbers.size()){
            throw new IllegalArgumentException("[ERROR] 로또 번호가 중복되지 않아야합니다.");
        }
    }

    private void validateRange(List<Integer> numbers){
        for(Integer number : numbers){
            if(number < 1 || number > 45){
                throw new IllegalArgumentException("[ERROR] 로또 번호가 유효한 범위가 아닙니다.");
            }
        }
    }

}
