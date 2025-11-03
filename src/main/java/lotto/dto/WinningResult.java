package lotto.dto;

import lotto.model.Rank;

public record WinningResult(Rank rank) {
    public static WinningResult of(final Rank rank) {
        return new WinningResult(rank);
    }

    public boolean isSameRank(final Rank rank) {
        return this.rank == rank;
    }

    @Override
    public String toString() {
        return rank.toString();
    }
}
