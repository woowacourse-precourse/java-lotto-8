package lotto.domain;

import java.util.Collections;
import java.util.List;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public LottoResult calculateResult(WinningLotto winningLotto) {
        LottoResult result = new LottoResult();

        for (Lotto lotto : lottos) {
            LottoRank rank = winningLotto.match(lotto);
            result.add(rank);
        }

        return result;
    }

    public List<Lotto> getIssuedLottos() {
        return Collections.unmodifiableList(lottos);
    }
}