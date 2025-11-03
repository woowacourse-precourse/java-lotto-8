package lotto.domain;

import java.util.List;

public class LottoGame {
    private final Lottos lottos;

    public LottoGame(Money money, LottosGenerator  lottosGenerator) {
        this.lottos = lottosGenerator.generate(money);
    }

    public LottoResult match(WinningLotto winningLotto) {
        return this.lottos.matchAll(winningLotto);
    }

    public List<Lotto> allLotto(){
        return this.lottos.allLotto();
    }
}
