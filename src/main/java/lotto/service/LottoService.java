package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;
import lotto.domain.WinningLotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class LottoService {

    // 로또 자동 발행
    public List<Lotto> generateLottos(int amount) {
        int count = amount / 1000;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            Collections.sort(numbers);
            lottos.add(new Lotto(numbers));
        }

        return lottos;
    }

    // 당첨 결과 계산
    public Result matchLottos(List<Lotto> lottos, WinningLotto winningLotto) {
        List<Rank> ranks = new ArrayList<>();

        for (Lotto lotto : lottos) {
            int matchCount = winningLotto.countMatch(lotto);
            boolean hasBonus = winningLotto.hasBonus(lotto);
            Rank rank = Rank.valueOf(matchCount, hasBonus);
            if (rank != Rank.MISS) {
                ranks.add(rank);
            }
        }

        return new Result(ranks);
    }

    // 총 수익률 계산
    public double calculateProfitRate(Result result, int purchaseAmount) {
        long totalPrize = 0L;
        Map<Rank, Integer> rankCountMap = result.getRankCountMap();

        for (Rank rank : rankCountMap.keySet()) {
            totalPrize += (long) rank.getPrize() * rankCountMap.get(rank);
        }

        return (double) totalPrize / purchaseAmount * 100;
    }
}
