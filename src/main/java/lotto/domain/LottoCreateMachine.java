package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class LottoCreateMachine {

    public static Lotto createLotto() {
        List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6)
                                            .stream().sorted().toList();
        return new Lotto(lottoNumbers);
    }
}
