package lotto.domain;

import java.util.Arrays;
import java.util.List;

public class Parser {
    public Lotto parseNumber(String inputString) {
        List<LottoNumber> numbers = Arrays.stream(inputString.split(","))
                .map(number -> LottoNumber.from(number.trim()))
                .toList();
        return Lotto.of(numbers);
    }
}
