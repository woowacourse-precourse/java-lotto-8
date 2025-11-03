package lotto.dto;

public record MatchCount (int matchNum, boolean isBonusMatched) {
    @Override
    public int matchNum() {
        return matchNum;
    }

    @Override
    public boolean isBonusMatched() {
        return isBonusMatched;
    }
}
