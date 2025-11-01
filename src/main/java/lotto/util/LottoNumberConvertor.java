package lotto.util;

import java.util.List;
import lotto.domain.LottoNumber;

public class LottoNumberConvertor {

    private LottoNumberConvertor() {
    }

    public static List<Integer> toInts(List<LottoNumber> numbers) {
        return numbers.stream().map(LottoNumber::toInt).toList();
    }

    public static List<LottoNumber> toLottoNumbers(List<Integer> numbers) {
        return numbers.stream().map(LottoNumber::new).toList();
    }
}
