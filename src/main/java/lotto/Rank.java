package lotto;

import java.text.NumberFormat;
import java.util.Locale;

public enum Rank {
	FIRST(6, false, 2_000_000_000, "6개 일치"),
	SECOND(5, true,  30_000_000,   "5개 일치, 보너스 볼 일치"),
	THIRD(5, false,  1_500_000,    "5개 일치"),
	FOURTH(4, false, 50_000,       "4개 일치"),
	FIFTH(3, false, 5_000,         "3개 일치"),
	MISS(0, false, 0,              "-");

	private final int match;
	private final boolean bonus;
	private final int prize;
	private final String label;

	Rank(int match, boolean bonus, int prize, String label) {
		this.match = match;
		this.bonus = bonus;
		this.prize = prize;
		this.label = label;
	}

	public int prize() {
		return prize;
	}

	public String labelWithPrize() {
		if (this == MISS) return "";
		final NumberFormat nf = NumberFormat.getInstance(Locale.KOREA);
		return String.format("%s (%s원)", label, nf.format(prize));
	}

	public static Rank of(int matchCount, boolean bonusMatch) {
		for (Rank r : Rank.values()) {
			if (r.match == matchCount && r.bonus == bonusMatch) return r;
		}
		return MISS;
	}
}
