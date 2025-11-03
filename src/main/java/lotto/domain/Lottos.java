package lotto.domain;

import java.util.List;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        validate(lottos);
        this.lottos = lottos;
    }

    private void validate(List<Lotto> lottos) {

    }

    public void judgeAll(WinningLotto winningLotto) {
        lottos.stream()
                .map(winningLotto::judge)
                .forEach(LottoPrize::countUp);
    }
}
