package lotto.service;

import lotto.model.RankType;

public class RankResolver {
    public static RankType resolve(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) {
            return RankType.FIRST;
        }
        if (matchCount == 5 && bonusMatch) {
            return RankType.SECOND;
        }
        if (matchCount == 5) {
            return RankType.THIRD;
        }
        if (matchCount == 4) {
            return RankType.FOURTH;
        }
        if (matchCount == 3) {
            return RankType.FIFTH;
        }
        return RankType.NONE;
    }
}