package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class LottoMachine {

    public Lottos createLottos(int amountPaid) {
        if (amountPaid % 1000 != 0) {
            throw new IllegalArgumentException();
        }

        int quantity = amountPaid / 1000;
        List<Lotto> lottos = IntStream.range(0, quantity)
                .mapToObj(i -> createLotto())
                .toList();

        return new Lottos(lottos);
    }

    public Map<LottoRank, Integer> calculateWinning(Lottos lottos, int[] winningNumbers, int bonusNumber) {
        List<MatchedResult> matchedResults = lottos.getMatchedResults(winningNumbers, bonusNumber);

        Map<LottoRank, Integer> winningResults = new HashMap<>();
        for (MatchedResult result : matchedResults) {
            LottoRank rank = LottoRank.find(result.getCountMatches(), result.isMatchedBonus());
            if (winningResults.containsKey(rank)) {
                int rankCount = winningResults.get(rank);
                winningResults.put(rank, ++rankCount);
            } else {
                winningResults.put(rank, 1);
            }
        }
        return winningResults;
    }

    public double calculateProfitRate(Map<LottoRank, Integer> winningResults, int amountPaid) {
        double totalPrize = winningResults.entrySet().stream()
                .mapToDouble(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
        return totalPrize / amountPaid * 100;
    }

    private Lotto createLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }


}
