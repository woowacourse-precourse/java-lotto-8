package lotto.model;

import java.util.HashSet;
import java.util.List;

public class LottoValidator {
    public static List<Integer> sortNumbers(List<Integer> numbers) {
        return numbers.stream().sorted().toList();
    }
}
