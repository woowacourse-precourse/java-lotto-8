package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

    public static Lottos empty() {
        return new Lottos();
    }

    public LottoResult matchAll(WinningLotto winningLotto) {
        LottoResult result = new LottoResult();
        for (Lotto lotto : lottos) {
            result.incrementRankCount(winningLotto.match(lotto));
        }
        return result;
    }

    public List<Lotto> allLotto() {
        return lottos;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Lottos lottos1 = (Lottos) o;
        return Objects.equals(lottos, lottos1.lottos);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(lottos);
    }

    @Override
    public String toString() {
        return "Lottos{" +
                "lottos=" + lottos +
                '}';
    }
}
