package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.util.Configs;

public class LottoMachine {

    private List<Integer> pickLottoNumbers() {
        List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(Configs.MIN_LOTTO_NUMBER.get(),
                Configs.MAX_LOTTO_NUMBER.get(), 6);
        return lottoNumbers;
    }

    public Lotto issueOneSetOfLotto() {
        Lotto lotto = new Lotto(pickLottoNumbers());
        return lotto;
    }

}
