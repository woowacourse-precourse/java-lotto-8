package lotto;

import java.util.ArrayList;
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
        Set<Integer> set = new HashSet<>(numbers);
        if(set.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 중복 번호는 허용되지 않습니다.");
        }
    }

    public Integer result(List<Integer> nums, int additionalNum) {
        validate(nums);
        List<Integer> copy = new ArrayList<>(numbers);
        copy.retainAll(nums);
        if (copy.size() == 5 && nums.contains(additionalNum) == true){
            return 3;
        }
        if (copy.size() == 6){
            return 4;
        }
        return copy.size() - 3;
    }
}
