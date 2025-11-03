package lotto.domain;

import java.util.List;
import lotto.Lotto;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public int getLottoCount() {
        return lottos.size();
    }

    public DrawResult drawBy(WinningNumbers winningNumbers) {
        DrawResult drawResult = DrawResult.create();

        for (Lotto lotto : lottos) {
            WinningRules winningRules = winningNumbers.checkWin(lotto);
            drawResult.addWinner(winningRules);
        }

        return drawResult;
    }

    public List<Lotto> asList() {
        return List.copyOf(lottos);
    }
}
