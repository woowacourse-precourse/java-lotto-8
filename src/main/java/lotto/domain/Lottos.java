package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public MatchedResult matchAll(WinningLottos winningLottos) {
        List<Rank> ranks = new ArrayList<>();
        for (Lotto lotto : lottos) {
            Optional<Rank> match = winningLottos.match(lotto);
            match.ifPresent(ranks::add);
        }
        return new MatchedResult(ranks);
    }

    public List<Lotto> getLottos() {
        return List.copyOf(lottos);
    }

    public Integer size() {
        return lottos.size();
    }
}
