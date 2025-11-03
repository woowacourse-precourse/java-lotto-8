package model;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MatchManager {
    public static int countMatches(Collection<Integer> winningNumbers, Collection<Integer> lotto) {
        Set<Integer> winSet = new HashSet<>(winningNumbers);
        return (int) lotto.stream()
                .filter(winSet::contains)
                .count();
    }

    public static boolean bonusMatch(int bonusNumber, List<Integer> lotto) {
        return lotto.contains(bonusNumber);
    }
}
