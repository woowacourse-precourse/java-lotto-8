package lotto;

import java.util.ArrayList;
import java.util.List;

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
    }

    public Integer result(List<Integer> nums, int addtionalNum) {
        validate(nums);
        List<Integer> copy = new ArrayList<>(numbers);
        copy.retainAll(nums);
        if (copy.size() == 5 && numbers.contains(addtionalNum) == true){
            return 3;
        }
        else if (copy.size() == 6 && numbers.contains(addtionalNum) == true){
            return 4;
        }
        return copy.size() - 3;
    }
}
