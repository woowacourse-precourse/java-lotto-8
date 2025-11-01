package lotto.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import lotto.domain.dto.WinningResult;

public class Lottos {
    List<Lotto> lottos = new ArrayList<>();

    public Lottos(List<Lotto> lottos) {
        validate(lottos);
        addExceptNull(lottos);
    }

    public WinningResult determineRanks(WinningNumbers winningNumbers) {
        HashMap<Rank, Integer> ranks = new HashMap<>();

        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.determineRank(lotto);
            addRank(ranks, rank);
        }

        return new WinningResult(ranks);
    }

    private void addRank(HashMap<Rank, Integer> ranks, Rank rank) {
        Integer count = ranks.get(rank);

        if (count == null) {
            ranks.put(rank, 1);
            return;
        }

        ranks.put(rank, count + 1);
    }


    private void validate(List<Lotto> lottos) {
        if (lottos == null || lottos.isEmpty()) {
            throw new IllegalArgumentException("최소 1장의 로또가 있어야 합니다.");
        }
    }

    private void addExceptNull(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            if (lotto == null) {
                continue;
            }
            this.lottos.add(lotto);
        }
    }
}
