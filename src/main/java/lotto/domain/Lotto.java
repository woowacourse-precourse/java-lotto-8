package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Lotto {
    private static final Long MATCH_COUNT_FOR_BONUS_CHECK = 5L;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        Set<Integer> distinctNumbers = new HashSet<>(numbers);
        if (distinctNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 숫자가 중복되었습니다.");
        }
    }

    public WinningRank getWinningRank(List<Integer> winningNumber, Integer bonusNumber) {
        Long matchCount = getMatchCount(winningNumber);
        boolean hasBonusMatch = hasBonusMatch(winningNumber, bonusNumber, matchCount);

        return WinningRank.getWinningRank(matchCount.intValue(), hasBonusMatch);
    }

    private Long getMatchCount(List<Integer> predictedNumber) {
        return numbers.stream()
                .filter(predictedNumber::contains)
                .count();
    }

    private boolean hasBonusMatch(List<Integer> predictedNumber, Integer bonusNumber, Long matchCount) {
        boolean hasBonusMatch = false;

        if (matchCount.equals(MATCH_COUNT_FOR_BONUS_CHECK)) {
            hasBonusMatch = predictedNumber.contains(bonusNumber);
        }

        return hasBonusMatch;
    }

    @Override
    public String toString() {
        return "[" + numbers.stream().sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(", ")) + "]";
    }
}
