package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.domain.Lottos;

public class LottoMachine {

    public Lottos issueLottos(int count) {
        List<Lotto> lottos = IntStream.range(0, count)
                .mapToObj(i -> createLotto())
                .toList();

        return new Lottos(lottos);
    }

    private Lotto createLotto() {
        List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);

        return new Lotto(lottoNumbers);
    }
}
