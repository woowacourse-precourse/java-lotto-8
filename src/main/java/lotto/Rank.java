package lotto;

import java.util.Arrays;

public enum Rank {
  FIRST(6, 2_000_000_000L),
  SECOND(5, 30_000_000L),
  THIRD(5, 1_500_000L),
  FOURTH(4, 50_000L),
  FIFTH(3, 5_000L),
  MISS(0, 0L);

  private final int matchCount;
  private final long prize;

  Rank(int matchCount, long prize) {
    this.matchCount = matchCount;
    this.prize = prize;
  }

  public static Rank valueOf(LottoMatchResult result) {
    if (result.matchCount() == 5 && result.isBonusMatch()) {
      return SECOND;
    }

    return Arrays.stream(values())
        .filter(rank -> rank.matchCount == result.matchCount())
        .filter(rank -> rank != SECOND)
        .findFirst()
        .orElse(MISS);
  }

  public long getPrize() {
    return prize;
  }

  public int getMatchCount() {
    return matchCount;
  }

}