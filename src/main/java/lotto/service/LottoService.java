package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.util.LottoNumberGenerator;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoService {

    private static final int LOTTO_PRICE = 1000;

    // 구입 금액만큼 로또를 구매
    public List<Lotto> buyLottos(int purchaseAmount) {
        int lottoCount = purchaseAmount / LOTTO_PRICE;
        return LottoNumberGenerator.generateLottos(lottoCount);
    }

    public Map<Rank, Integer> calculateResults(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        // EnumMap을 사용하면 Enum 순서대로 정렬되는 장점이 있음
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        // 맵을 0으로 초기화
        Arrays.stream(Rank.values()).forEach(rank -> results.put(rank, 0));

        for (Lotto lotto : purchasedLottos) { // Indent 1
            Rank rank = winningLotto.calculateRank(lotto); // Indent 2
            results.put(rank, results.get(rank) + 1); // Indent 2
        }
        return results;
    }

    public double calculateProfitRate(int purchaseAmount, Map<Rank, Integer> results) {
        long totalPrize = 0;
        // 총 상금 계산
        for (Map.Entry<Rank, Integer> entry : results.entrySet()) { // Indent 1
            totalPrize += (long) entry.getKey().getPrizeMoney() * entry.getValue(); // Indent 2
        }

        if (purchaseAmount == 0) { // Indent 1
            return 0.0;
        }

        // (총 상금 / 구매 금액) * 100
        return (double) totalPrize / purchaseAmount * 100.0;
    }
}