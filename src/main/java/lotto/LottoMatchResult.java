package lotto;

import lotto.constants.ErrorMessages;

public record LottoMatchResult(int matchCount, boolean isBonusMatch) {
  private static final int MIN_MATCH_COUNT = 0;
  private static final int MAX_MATCH_COUNT = 6;

  public LottoMatchResult {
    validateMatchCount(matchCount);
  }

  private void validateMatchCount(int matchCount) {
    checkMatchCountRange(matchCount);
  }

  private void checkMatchCountRange(int matchCount) {
    if (matchCount < MIN_MATCH_COUNT || matchCount > MAX_MATCH_COUNT) {
      throw new IllegalArgumentException(ErrorMessages.INVALID_MATCH_COUNT_RANGE);
    }
  }
}
