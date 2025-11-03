package lotto.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lotto.message.LottoResultMessage;
import lotto.model.Rank;

public class CalculateRank {

	// 상태를 가지지 않고, 매번 메소드 호출 시 데이터를 받음
	public void printStatistics(List<List<Integer>> purchasedLottos, List<Integer> goalNumbers, int bonusNumber) {
		Map<Rank, Integer> rankCounts = new HashMap<>();
		for (Rank rank : Rank.values()) {
			rankCounts.put(rank, 0);
		}

		int totalPrize = 0;
		for(List<Integer> lotto : purchasedLottos) {
			Rank rank = calculateRank(lotto, goalNumbers, bonusNumber);
			rankCounts.put(rank, rankCounts.get(rank) + 1);
			totalPrize += rank.getPrizeMoney();
		}

		int totalPurchase = purchasedLottos.size() * 1_000;
		double yield = totalPrize / (double) totalPurchase * 100;

		System.out.println(LottoResultMessage.MATCH_3.format(rankCounts.get(Rank.FIFTH)));
		System.out.println(LottoResultMessage.MATCH_4.format(rankCounts.get(Rank.FOURTH)));
		System.out.println(LottoResultMessage.MATCH_5.format(rankCounts.get(Rank.THIRD)));
		System.out.println(LottoResultMessage.MATCH_5_BONUS.format(rankCounts.get(Rank.SECOND)));
		System.out.println(LottoResultMessage.MATCH_6.format(rankCounts.get(Rank.FIRST)));
		System.out.println(LottoResultMessage.PROFIT_RATE.format(yield));
	}

	private Rank calculateRank(List<Integer> lotto, List<Integer> goalNumbers, int bonusNumber) {
		long matchCount = lotto.stream().filter(goalNumbers::contains).count();
		boolean bonusMatch = lotto.contains(bonusNumber);

		if (matchCount == 6) return Rank.FIRST;
		if (matchCount == 5 && bonusMatch) return Rank.SECOND;
		if (matchCount == 5) return Rank.THIRD;
		if (matchCount == 4) return Rank.FOURTH;
		if (matchCount == 3) return Rank.FIFTH;
		return Rank.MISS;
	}
}
