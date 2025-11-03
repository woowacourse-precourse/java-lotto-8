package lotto.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.dto.StatisticsDTO;
import lotto.dto.WinningNumberDTO;
import lotto.strategy.NumberGenerator;

public class LottoService {

    private static final int LOTTO_PRICE = 1000;
    private final NumberGenerator numberGenerator;

    public LottoService(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public Lottos purchaseLottos(int purchaseMoney) {
        int purchaseCount = purchaseMoney / LOTTO_PRICE;

        List<Lotto> lottoList = Stream.generate(numberGenerator::generate)
                .limit(purchaseCount)
                .map(Lotto::new)
                .toList();

        return new Lottos(lottoList);
    }

    public StatisticsDTO calculateStatistics(Lottos lottos, WinningNumberDTO winningDTO, int purchaseMoney) {
        Lotto winning = new Lotto(winningDTO.winning());
        int bonus = winningDTO.bonus();
        WinningLotto winningLotto = new WinningLotto(winning, bonus);

        Map<Rank, Integer> statistics = lottos.calculateStatistics(winningLotto);
        double profitRate = calculateProfitRate(statistics, purchaseMoney);

        return new StatisticsDTO(statistics, profitRate);
    }

    private double calculateProfitRate(Map<Rank, Integer> statistics, int purchaseMoney) {
        long totalPrize = 0L;
        for (Map.Entry<Rank, Integer> entry : statistics.entrySet()) {
            totalPrize += (entry.getKey().getPrizeMoney() * entry.getValue());
        }

        return ((double) totalPrize / purchaseMoney) * 100.0;
    }
}
