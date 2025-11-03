package lotto.domain;

import lotto.util.LottoCreator;

import java.util.ArrayList;
import java.util.List;

public class PlayerLotto {
    private List<Lotto> lottos;

    public PlayerLotto(int count) {
        this.lottos = new ArrayList<>();
        createLottos(count);
    }

    private void createLottos(int count) {
        LottoCreator.getPlayerLottos(this.lottos, count);
    }

    public int size() {
        return this.lottos.size();
    }

    public Lotto getLotto(int index) {
        return this.lottos.get(index);
    }

    public boolean isContain(int bonus, int index) {
        return lottos.get(index).isContain(bonus);
    }
}
