package lotto.domain;

import java.util.List;

import lotto.service.CalculatePurchase;
import lotto.view.Input;

public class Lotto {

	private final Input input;

	private final CalculatePurchase calculatePurchase;

	public Lotto(Input input, CalculatePurchase calculatePurchase) {
		this.input = input;
		this.calculatePurchase = calculatePurchase;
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

