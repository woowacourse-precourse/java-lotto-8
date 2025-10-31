package lotto.helper;

import java.util.List;
import lotto.Lotto;
import lotto.LottoNumber;

public class TestLottoFactory {
    private TestLottoFactory() {
    }

    public static Lotto create(Integer... numbers) {
        List<LottoNumber> lottoNumbers = LottoNumberHelper.toLottoNumbers(numbers);
        return new Lotto(lottoNumbers);
    }
}
