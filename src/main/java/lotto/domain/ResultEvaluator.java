package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class ResultEvaluator {
    private ResultEvaluator() {}

    public static Rank evaluate(final Lotto lotto,
                                final List<Integer> winning,
                                final int bonus) {
        int matches = countMatches(lotto.getNumbers(), winning);
        boolean bonusMatched = lotto.getNumbers().contains(bonus);
        return Rank.of(matches, bonusMatched);
    }

    private static int countMatches(final List<Integer> ticket,
                                    final List<Integer> winning) {
        Set<Integer> w = new HashSet<>(winning);
        int count = 0;
        for (int n : ticket) {
            if (w.contains(n)) count++;
        }
        return count;
    }
}
