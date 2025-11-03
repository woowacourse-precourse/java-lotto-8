package lotto.dto;

import lotto.model.Rank;

import java.util.List;

public record WinningResults(List<WinningResult> results) {
    public WinningResults {
        results = List.copyOf(results);
    }

    public static WinningResults of(final List<WinningResult> results) {
        return new WinningResults(results);
    }

    public long getNumberOfMatched(final Rank rank) {
        return results.stream()
                .filter(result -> result.isSameRank(rank))
                .count();
    }
}
