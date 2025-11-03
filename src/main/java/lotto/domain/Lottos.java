package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class Lottos {
    private final List<Lotto> lottos;

    private Lottos() {
        this.lottos = new ArrayList<>();
    }

    private Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public static Lottos of(List<Lotto> lottos) {
        return new Lottos(lottos);
    }

    public Lottos add(Lotto lotto) {
        List<Lotto> lottoTickets = this.lottos;
        lottoTickets.add(lotto);
        return new Lottos(lottoTickets);
    }
}
