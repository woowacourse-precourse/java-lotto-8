package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoStore {

    private final LottoGenerator generator = new LottoGenerator();

    public List<Lotto> purchaseLottos(int amount) {
        int count = amount / 1000;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            lottos.add(generator.generate());
        }
        return lottos;
    }
}
