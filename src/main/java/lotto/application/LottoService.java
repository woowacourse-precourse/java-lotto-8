package lotto.application;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoService {
    private static final int LOTTO_PRICE = 1_000;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_NUMBERS_COUNT = 6;

    public List<Lotto> purchaseLottos(int purchaseAmount) {
        int lottoCount = calculateLottoCount(purchaseAmount);
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < lottoCount; i++) {
            List<Integer> numbers = generateLottoNumbers();
            lottos.add(new Lotto(numbers));
        }

        return lottos;
    }

    private int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }

    private List<Integer> generateLottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_NUMBERS_COUNT);
    }

    public Map<Rank, Integer> calculateResults(List<Lotto> lottos, WinningNumbers winningNumbers) {
        Map<Rank, Integer> results = initializeResults();

        for (Lotto lotto : lottos) {
            Rank rank = lotto.determineRank(winningNumbers);
            results.put(rank, results.get(rank) + 1);
        }

        return results;
    }

    private Map<Rank, Integer> initializeResults() {
        Map<Rank, Integer> results = new HashMap<>();
        for (Rank rank : Rank.values()) {
            results.put(rank, 0);
        }
        return results;
    }

    public double calculateProfitRate(int purchaseAmount, Map<Rank, Integer> results) {
        long totalPrize = calculateTotalPrize(results);
        return (double) totalPrize / purchaseAmount * 100;
    }

    private long calculateTotalPrize(Map<Rank, Integer> results) {
        long totalPrize = 0;
        for (Rank rank : Rank.values()) {
            totalPrize += (long) rank.getPrize() * results.get(rank);
        }
        return totalPrize;
    }
}

