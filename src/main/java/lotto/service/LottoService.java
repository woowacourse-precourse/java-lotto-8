package lotto.service;

import lotto.domain.Lottos;
import lotto.strategy.NumberGenerator;

public class LottoService {

    private final NumberGenerator numberGenerator;

    public LottoService(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public Lottos purchaseLottos(int PurchaseMoney) {

    }

    public StatisticsDTO calculateStatistics(Lottos lottos, WinningNumberDTO winningDTO) {

    }
}
