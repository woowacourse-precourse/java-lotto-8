package lotto;


import java.util.EnumMap;
import java.util.Map;

public class Statistics {
	private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
	private final int spent;

	public Statistics(int spent) {
		this.spent = spent;
		initCounts();
	}

	private void initCounts() {
		for (Rank r : Rank.values()) counts.put(r, 0);
	}

	public void add(Rank rank) {
		counts.put(rank, counts.get(rank) + 1);
	}

	public double profitRate() {
		long totalPrize = 0;
		for (Map.Entry<Rank, Integer> e : counts.entrySet()) {
			totalPrize += (long) e.getKey().prize() * e.getValue();
		}
		if (spent == 0) return 0.0;
		return (totalPrize * 100.0) / spent;
	}

	public void print() {
		System.out.println("당첨 통계");
		System.out.println("---");
		printLine(Rank.FIFTH);
		printLine(Rank.FOURTH);
		printLine(Rank.THIRD);
		printLine(Rank.SECOND);
		printLine(Rank.FIRST);
		System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate());
	}

	private void printLine(Rank rank) {
		final String label = rank.labelWithPrize();
		if (label.isEmpty()) return;
		System.out.printf("%s - %d개%n", label, counts.get(rank));
	}
}
