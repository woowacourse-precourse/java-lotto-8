package lotto.presenter;

import lotto.domain.*;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoGame {
    private final LottoService lottoService = new LottoService();

    public void run() {
        try {
            int money = InputView.inputMoney();
            List<Lotto> lottos = lottoService.generateLottos(money);
            OutputView.printLottos(lottos);

            List<Integer> winningNumbers = InputView.inputWinningNumbers();
            int bonusNumber = InputView.inputBonusNumber();
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

            Map<Rank, Integer> results = lottoService.matchResult(lottos, winningLotto);
            double rate = lottoService.calculateProfitRate(results, money);
            OutputView.printStatistics(results, rate);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            run(); // 잘못된 입력 시 재시도
        }
    }
}
