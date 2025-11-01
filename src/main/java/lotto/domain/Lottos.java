package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class Lottos {
    private final List<Lotto> lottos = new ArrayList<>();

    public Lottos(int purchaseCount) {
        for (int i = 0; i < purchaseCount; i++) {
            lottos.add(LottoGenerator.generateRandomNumbers());
        }
    }

    public List<Lotto> getLottos() {
        return List.copyOf(lottos);
    }

    public List<LottoReward> compareWinnerNumbers(WinnerNumber winnerNumber) {
        return lottos.stream()
                .map(winnerNumber::findLottoReward)
                .toList();
    }
}
