package lotto;

public class MatchedResult {

    private final int countMatches;
    private final boolean isMatchedBonus;

    public MatchedResult(int countMatches, boolean isMatchedBonus) {
        this.countMatches = countMatches;
        this.isMatchedBonus = isMatchedBonus;
    }

    public int getCountMatches() {
        return countMatches;
    }

    public boolean isMatchedBonus() {
        return isMatchedBonus;
    }
}
