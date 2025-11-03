package lotto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoStore;
import lotto.domain.Lottos;
import lotto.domain.RankStatistics;
import lotto.domain.lottogenerator.RandomLottoGenerator;
import lotto.dto.LottosResult;
import lotto.dto.StatisticsResult;
import lotto.util.InputHandler;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGame {

    public void run() {
        Lottos purchasedLottos = InputHandler.retryOnInvalidInput(this::purchaseLottos);
        LottoMachine lottoMachine = setupLottoMachine();
        RankStatistics statistics = lottoMachine.draw(purchasedLottos);
        showStatistics(statistics, purchasedLottos);
    }

    private Lottos purchaseLottos() {
        int purchasedAmount = InputView.readPurchaseAmount();
        LottoStore lottoStore = new LottoStore(new RandomLottoGenerator());
        Lottos purchasedLottos = lottoStore.issueTickets(purchasedAmount);
        showPurchasedLottos(purchasedLottos);
        return purchasedLottos;
    }

    private void showPurchasedLottos(Lottos lottos) {
        int purchasedQuantity = lottos.getPurchasedQuantity();
        LottosResult lottosResult = LottosResult.from(lottos);
        OutputView.showPurchasedLottos(purchasedQuantity, lottosResult);
    }

    private LottoMachine setupLottoMachine() {
        Lotto winningLotto = InputHandler.retryOnInvalidInput(this::readWinningNumbers);
        return InputHandler.retryOnInvalidInput(() -> readBonusNumber(winningLotto));
    }

    private Lotto readWinningNumbers() {
        List<Integer> winningNumbers = InputView.readWinningNumbers();
        return new Lotto(winningNumbers);
    }

    private LottoMachine readBonusNumber(Lotto winningLotto) {
        int bonusNumber = InputView.readBonusNumber();
        return new LottoMachine(winningLotto, bonusNumber);
    }

    private void showStatistics(RankStatistics rankStatistics, Lottos lottos) {
        double profit = rankStatistics.calculateProfitRate(lottos.getPurchasedAmount());
        StatisticsResult statisticsResult = StatisticsResult.from(rankStatistics, profit);
        OutputView.showStatistics(statisticsResult);
    }
}
