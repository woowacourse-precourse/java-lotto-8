package lotto.controller;

import lotto.Lotto;
import lotto.LottoResult;
import lotto.Lottos;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final LottoService lottoService = new LottoService();

    public void runLotto() {
        // ===== 금액 입력 =====
        int inputMoney = InputView.inputMoney();
        Lottos lottos = lottoService.createLottos(inputMoney);

        // ===== 발행된 로또 출력 =====
        OutputView.printLottos(lottos);

        // ===== 당첨 번호 입력 =====
        Lotto winningLotto = new Lotto(InputView.inputWinningNumbers());
        int bonusNumber = InputView.inputBonusNumber();

        // ===== 결과 출력 ======
        LottoResult lottoResult = new LottoResult(lottos.getLottos(), winningLotto, bonusNumber);

        OutputView.printStatistics(lottoResult);
        OutputView.printEarningRate(lottoResult.calculateEarningRate(inputMoney));
    }

}
