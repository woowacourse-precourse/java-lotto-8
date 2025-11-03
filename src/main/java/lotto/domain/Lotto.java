package lotto.domain;

import java.util.List;

import lotto.service.CalculatePurchase;
import lotto.service.CalculateRank;
import lotto.view.Input;

public class Lotto {

	private final Input input;

	private final CalculatePurchase calculatePurchase;

	private final CalculateRank calculateRank;

	public Lotto(Input input, CalculatePurchase calculatePurchase, CalculateRank calculateRank) {
		this.input = input;
		this.calculatePurchase = calculatePurchase;
		this.calculateRank = calculateRank;
	}

	public List<List<Integer>> purchaseAndPrintLottos() {
        int purchase = input.readInputPurchase();
		List<List<Integer>> lottos = calculatePurchase.generateLottos(purchase);
		calculatePurchase.printLottos(lottos);
		return lottos;
	}

	public List<Integer> goalNumbers() {
		return input.readInputGoalNumber();
	}

	public int bonusNumber() {
		return input.readInputBonus(goalNumbers());
	}

}

