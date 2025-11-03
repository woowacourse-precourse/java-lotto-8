package lotto;

public class LottoResult {
    int matchCount;
    boolean bonus;

    public LottoResult() {
        this.matchCount = 0;
        this.bonus = false;

    }

    public void bonusMatched() {
        this.bonus = true;
    }

    public void addMatchCount() {
        matchCount++;
    }
}
