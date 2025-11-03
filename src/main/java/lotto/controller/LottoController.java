package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.service.LottoService;
import lotto.service.LottoResultService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {

	private final LottoService lottoService = new LottoService();
	private final LottoResultService resultService = new LottoResultService();
	private final InputView inputView = new InputView();
	private final OutputView outputView = new OutputView();

	public void run() {
		int purchaseAmount = inputView.inputPurchaseAmount();
		List<Lotto> purchasedLottos = lottoService.buyLottos(purchaseAmount);
		outputView.printPurchasedLottos(purchasedLottos);

		Lotto winningLotto = inputView.inputWinningLotto();
		int bonusNumber = inputView.inputBonusNumber(winningLotto);

		Map<Rank, Integer> results = resultService.calculateResults(purchasedLottos, winningLotto, bonusNumber);
		outputView.printStatistics(results);
	}
}
