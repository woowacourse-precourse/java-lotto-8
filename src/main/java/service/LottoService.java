package service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static LottoConstant.LottoConstantNumber.*;

public class LottoService {
    public List<Integer> getLotto() {
        return Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE).stream().sorted().collect(Collectors.toList());
    }

    public List<Lotto> publishLottos(int count) {
        return IntStream.range(0, count).mapToObj(i -> new Lotto(getLotto())).collect(Collectors.toList());
    }

    private Rank verifyRank(Lotto lotto, List<Integer> winningNumbers, int bonus) {
        int matchRank = lotto.countMatch(winningNumbers);
        boolean verifyBonus = lotto.bonusContains(bonus);
        return Rank.of(matchRank, verifyBonus);
    }

    public Map<Rank, Long> checkResults(List<Lotto> lottos, List<Integer> winningNumbers, int bonus) {
        return lottos.stream().map(lotto -> verifyRank(lotto, winningNumbers, bonus)).collect(Collectors.groupingBy(rank -> rank, Collectors.counting()));
    }

    public double getProfitRate(Map<Rank, Long> results, int totalPurchase) {
        long totalPrize = results.entrySet().stream().mapToLong(e -> e.getKey().getMoney() * e.getValue()).sum();
        return Math.round(((double) totalPrize / totalPurchase) * PERCENT_SCALING) / DOUBLE_PERCENT;
    }
}
