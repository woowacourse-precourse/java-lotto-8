package lotto.helper;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;

public class TestLottoFactory {
    private TestLottoFactory() {
    }

    public static Lotto create(Integer... numbers) {
        List<LottoNumber> lottoNumbers = LottoNumberHelper.toLottoNumbers(numbers);
        return new Lotto(lottoNumbers);
    }
}
