package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {
    public static void lottoNumberValidate(Lotto myLotto) {
        List<Integer> numbers = myLotto.getNumbers();

        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }

        for (int num : numbers) {
            if (num < 1 || num > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }
}
