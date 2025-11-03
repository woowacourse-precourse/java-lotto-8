package lotto.generator;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.model.Lotto;

public class RandomLottoGenerator implements LottoGenerator {
    @Override
    public Lotto generate() {
        List<Integer> lottoNumbers = pickLottoNumber();
        return new Lotto(lottoNumbers);
    }

    private List<Integer> pickLottoNumber() {
        return Randoms.pickUniqueNumbersInRange(LOTTO_NUMBER_START, LOTTO_NUMBER_END, LOTTO_SIZE);
    }
}
