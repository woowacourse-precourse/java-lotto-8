package lotto.service;

import java.util.EnumMap;
import java.util.Map;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

public class LottoMatchService {

    public LottoResult match(LottoTicket lottoTicket, WinningNumbers winningNumbers, int purchaseAmount) {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);

        lottoTicket.getLottos().forEach(lotto -> {
            Rank rank = winningNumbers.checkRank(lotto);
            rankCounts.put(rank, rankCounts.getOrDefault(rank, 0) + 1);
        });

        return new LottoResult(rankCounts, purchaseAmount);
    }
}