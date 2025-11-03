package lotto.domain;

import java.util.List;

public class LottoNumberParser {

    private LottoNumberParser() {
    }

    public static List<Integer> toInts(List<LottoNumber> numbers) {
        return numbers.stream().map(LottoNumber::toInt).toList();
    }

    public static List<LottoNumber> toLottoNumbers(List<Integer> numbers) {
        return numbers.stream().map(LottoNumber::new).toList();
    }
}
