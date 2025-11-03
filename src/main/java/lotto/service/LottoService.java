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

    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    // 로또 자동 발행
    public List<Lotto> generateLottos(int amount) {
        int count = amount / LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);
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

        for (Map.Entry<Rank, Integer> entry : rankCountMap.entrySet()) {
            totalPrize += (long) entry.getKey().getPrize() * entry.getValue();
        }

        return ((double) totalPrize / purchaseAmount) * 100;
    }
}