package lotto;

import java.util.List;

public class Lottos {
    private final List<Lotto> lottos;
    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public long totalAmount(WinningNumbers winningNumbers) {
        return lottos.stream()
                .mapToLong(l -> l.amount(winningNumbers))
                .sum();
    }
}
