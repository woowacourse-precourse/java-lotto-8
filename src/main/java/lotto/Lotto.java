package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers; // 정렬 보장

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        this.numbers = Collections.unmodifiableList(copy);
    }

    private void validate(List<Integer> nums) {
        LottoValidator.validateSixNumbers(nums);
        Set<Integer> set = new HashSet<>(nums);
        if (set.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
        }
        for (Integer n : nums) {
            LottoValidator.validateRange(n);
        }
    }

    public List<Integer> numbers() {
        return numbers;
    }

    public boolean contains(int n) {
        return numbers.contains(n);
    }

    public long matchCount(Set<Integer> target) {
        return numbers.stream().filter(target::contains).count();
    }
}
