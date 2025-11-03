package lotto.view;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {

	public void printPurchasedLottos(List<Lotto> lottos) {
		printCount(lottos.size());
		printLottoNumbers(lottos);
		System.out.println();
	}

	private void printCount(int count) {
		System.out.println(count + "개를 구매했습니다.");
	}

	private void printLottoNumbers(List<Lotto> lottos) {
		for (Lotto lotto : lottos) {
			String sortedNumbers = lotto.getNumbers().stream()
				.sorted()
				.map(String::valueOf)
				.collect(Collectors.joining(", ", "[", "]"));
			System.out.println(sortedNumbers);
		}
	}

	public void printStatistics(Map<Rank, Integer> result) {
		System.out.println("당첨 통계");
		System.out.println("---");
		printRank(result);
		printProfitRate(result);
	}

	public void printRank(Map<Rank, Integer> result) {
		List<Rank> order = List.of(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST);
		for (Rank rank : order) {
			int count = result.getOrDefault(rank, 0);
			System.out.println(buildResultLine(rank, count));
		}
	}

	private String buildResultLine(Rank rank, int count) {
		if (rank == Rank.SECOND) {
			return String.format("5개 일치, 보너스 불일치 (%,d원) - %d개", rank.getPrize(), count);
		}
		if (rank == Rank.FIRST) {
			return String.format("6개 일치 (%,d원) - %d개", rank.getPrize(), count);
		}
		return String.format("%d개 일치 (%,d원) - %d개", getMatchCount(rank), rank.getPrize(), count);
	}

	private int getMatchCount(Rank rank) {
		if (rank == Rank.THIRD) {
			return 5;
		}
		if (rank == Rank.FOURTH) {
			return 4;
		}
		if (rank == Rank.FIFTH) {
			return 3;
		}
		return 0;
	}

	private void printProfitRate(Map<Rank, Integer> result) {
		int totalPrize = result.entrySet().stream()
			.mapToInt(e -> e.getKey().getPrize() * e.getValue())
			.sum();
		int totalCost = result.values().stream().mapToInt(Integer::intValue).sum() * 1000;
		double rate = totalCost == 0 ? 0 : (double) totalPrize / totalCost * 100;
		System.out.printf("총 수익률은 %.1f%%입니다.%n", Math.round(rate * 10) / 10.0);
	}
}
