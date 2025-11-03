package lotto.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lotto.model.Rank;

public class CalculateRank {

	private final List<List<Integer>> purchasedLottos;
	private final List<Integer> goalNumbers;
	private final int bonusNumber;

	public CalculateRank(List<List<Integer>> purchasedLottos, List<Integer> goalNumbers, int bonusNumber) {
		this.purchasedLottos = purchasedLottos;
		this.goalNumbers = goalNumbers;
		this.bonusNumber = bonusNumber;
	}


	private Rank calulateRank(List<Integer> lotto) {
		long matchCount = lotto.stream().filter(goalNumbers::contains).count();
		boolean bonusMatch = lotto.contains(bonusNumber);

		if (matchCount == 6) {
			return Rank.FIRST;
		}
		if (matchCount == 5 && bonusMatch) {
			return Rank.SECOND;
		}
		if (matchCount == 5) {
			return Rank.THIRD;
		}
		if (matchCount == 4) {
			return Rank.FOURTH;
		}
		if (matchCount == 3) {
			return Rank.FIFTH;
		}
		return Rank.MISS;
	}
	}
}
