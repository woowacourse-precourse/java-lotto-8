package lotto.util;

import java.util.List;

public class Splitter {
    public List<String> splitNumbers(String numbers) {
        return List.of(numbers.split(","));
    }
}
