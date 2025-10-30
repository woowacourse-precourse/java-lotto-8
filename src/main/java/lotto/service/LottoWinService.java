package lotto.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoMatcher;
import lotto.model.LottoRank;

public class LottoWinService {

    public Map<LottoRank, Integer> getWinningResult(int bonusNumber, List<Integer> winningNumbers, List<Lotto> lottos) {
        LottoMatcher matcher = new LottoMatcher(bonusNumber, winningNumbers);

        Map<LottoRank, Integer> rankResult = new HashMap<>();

        for (int ticket = 0; ticket < lottos.size(); ticket++) {
            Lotto lotto = lottos.get(ticket);
            List<Integer> lottoNumber = lotto.get();

            int winningCount = matcher.countWinningNumber(lottoNumber);
            boolean isHasBonus = matcher.isHasBonusNumber(lottoNumber);

            LottoRank rank = LottoRank.from(winningCount, isHasBonus);

            if (rank == null) {
                continue;
            }

            int count = 1;
            if (rankResult.get(rank) != null) {
                count += rankResult.get(rank); // 등수 count 누적
            }
            rankResult.put(rank, count);
        }
        return rankResult;
    }

    public double rateOfReturn(Map<Integer, Integer> winningResult) {
        // TODO: 로또 수익률 계산
        return 0.0;
    }
}
