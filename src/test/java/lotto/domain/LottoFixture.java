package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoFixture {
    public static Lotto createLotto(int... numbers) {
        List<LottoNumber> lottoNumbers = new ArrayList<>();

        for (int number : numbers) {
            LottoNumber lottoNumber = new LottoNumber(number);
            lottoNumbers.add(lottoNumber);
        }

        return new Lotto(lottoNumbers);
    }
}