package lotto.model;

import java.util.List;

public class LottoStatistics {
    private int third = 0, fourth = 0, fifth = 0, fifthBonus = 0, sixth = 0;

    public LottoStatistics(List<LottoMatchResult> results) {
        calculate(results);
    }

    private void calculate(List<LottoMatchResult> results) {
        for (LottoMatchResult result : results) {
            int match = result.getMatchCount();
            boolean bonus = result.getMatchBonus();

            if (match == 3) { third++; continue; }
            if (match == 4) { fourth++; continue; }
            if (match == 5 && bonus) { fifthBonus++; continue; }
            if (match == 5) { fifth++; continue; }
            if (match == 6) { sixth++; }
        }
    }

    public int getThird() {
        return third;
    }
    public int getFourth() {
        return fourth;
    }
    public int getFifth() {
        return fifth;
    }
    public int getFifthBonus() {
        return fifthBonus;
    }
    public int getSixth() {
        return sixth;
    }
}