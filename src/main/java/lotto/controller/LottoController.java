package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.service.CalculatePurchase;
import lotto.service.CalculateRank;
import lotto.view.Input;

public class LottoController {

	public void run() {
		Input input = new Input();
		CalculatePurchase calculatePurchase = new CalculatePurchase();
		CalculateRank calculateRank = new CalculateRank();

		Lotto lotto = new Lotto(input, calculatePurchase, calculateRank);

		List<List<Integer>> purchasedLottos = lotto.purchaseAndPrintLottos();
		List<Integer> goalNumbers = lotto.goalNumbers();
		int bonusNumber = lotto.bonusNumber();

		calculateRank.printStatistics(purchasedLottos, goalNumbers, bonusNumber);
	}
}
