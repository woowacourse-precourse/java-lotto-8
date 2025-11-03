package lotto.helper;

import java.util.Arrays;
import java.util.List;
import lotto.domain.LottoNumber;

public class LottoNumberHelper {

    private LottoNumberHelper() {
    }

    public static List<LottoNumber> toLottoNumbers(Integer... numbers) {
        return Arrays.stream(numbers).map(LottoNumber::new).toList();
    }
}
