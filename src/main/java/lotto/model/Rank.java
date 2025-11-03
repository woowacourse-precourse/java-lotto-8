package lotto.model;

public enum Rank {
	FIRST(6, false, 2_000_000_000),
	SECOND(5, true, 30_000_000),
	THIRD(5, false, 1_500_000),
	FOURTH(4, false, 50_000),
	FIFTH(3, false, 5_000),
	MISS(0, false, 0);

	private final int matchCount;
	private final boolean hasBonus;
	private final int prizeMoney;

	Rank(int matchCount, boolean hasBonus, int prizeMoney) {
		this.matchCount = matchCount;
		this.hasBonus = hasBonus;
		this.prizeMoney = prizeMoney;
	}

	public int getMatchCount() {
		return matchCount;
	}
	public boolean hasBonus() {
		return hasBonus;
	}
	public int getPrizeMoney() {
		return prizeMoney;
	}
}
