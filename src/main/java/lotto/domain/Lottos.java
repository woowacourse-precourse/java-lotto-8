package lotto.domain;

import lotto.strategy.NumberFactory;
import lotto.strategy.RandomNumberFactory;

import java.util.ArrayList;
import java.util.List;

import static lotto.view.InputView.UNIT;

public class Lottos {
    private final NumberFactory factory;
    private final List<Lotto> lottos = new ArrayList<>();
    private final long purchaseAmount;

    public Lottos(long purchaseAmount) {
        this.factory = new RandomNumberFactory();
        this.purchaseAmount = purchaseAmount;

        for (int i = 0; i < getLottoNum(); i++) {
            addLotto(new Lotto(factory.createNumbers()));
        }
    }

    private void addLotto(Lotto lotto) {
        lottos.add(lotto);
    }

    public int getLottoNum() {
        return (int) purchaseAmount / UNIT;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < getLottoNum(); i++) {
            sb.append(lottos.get(i).toString());
        }
        return sb.toString();
    }
}
