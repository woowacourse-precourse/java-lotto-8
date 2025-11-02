package lotto;

public record LottoMatchResult(int matchCount, boolean isBonusMatch) {
  public LottoMatchResult {
    validateMatchCount(matchCount);
  }

  private void validateMatchCount(int matchCount) {
    checkMatchCountRange(matchCount);
  }

  private void checkMatchCountRange(int matchCount) {
    if (matchCount < 0 || matchCount > 6) {
      throw new IllegalArgumentException("[ERROR] 일치 개수는 0~6 사이여야 합니다.");
    }
  }
}
