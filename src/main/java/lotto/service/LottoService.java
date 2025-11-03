package lotto.service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.constants.LottoConfig;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

public class LottoService {

    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoService(LottoNumberGenerator lottoNumberGenerator) {
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / LottoConfig.LOTTO_PRICE.getValue();
    }

    public List<Lotto> generateLottos(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> generateLotto())
                .collect(Collectors.toList());
    }

    private Lotto generateLotto() {
        List<Integer> numbers = lottoNumberGenerator.generateNumbers();
        return new Lotto(numbers);
    }

    public Map<Rank, Integer> calculateStatistics(List<Lotto> userLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }

        for (Lotto userLotto : userLottos) {
            Rank rank = winningLotto.checkRank(userLotto);
            statistics.put(rank, statistics.get(rank) + 1);
        }
        return statistics;
    }

    public double calculateProfitRate(Map<Rank, Integer> statistics, int purchaseAmount) {
        long totalPrize = statistics.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();

        if (purchaseAmount == 0) {
            return 0.0;
        }

        return ((double) totalPrize / purchaseAmount) * 100.0;
    }

}
