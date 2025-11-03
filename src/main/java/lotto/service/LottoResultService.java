package lotto.service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import lotto.domain.Lotto;
import lotto.domain.Rank;

public class LottoResultService {

	public Map<Rank, Integer> calculateResults(List<Lotto> purchasedLottos, Lotto winningLotto, int bonus) {
		Map<Rank, Integer> result = new EnumMap<>(Rank.class);
		for (Lotto lotto : purchasedLottos) {
			Rank rank = getRank(lotto, winningLotto, bonus);
			result.put(rank, result.getOrDefault(rank, 0) + 1);
		}
		return result;
	}

	private Rank getRank(Lotto lotto, Lotto winningLotto, int bonus) {
		int matchCount = lotto.countMatch(winningLotto);
		boolean bonusMatch = lotto.contains(bonus);
		return Rank.of(matchCount, bonusMatch);
	}
}
