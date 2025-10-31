package lotto;

import java.util.List;
import java.util.Objects;

public class MachedResult {

    private final List<Rank> ranks;

    public MachedResult(List<Rank> ranks) {
        this.ranks = ranks;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MachedResult that = (MachedResult) o;
        return Objects.equals(ranks, that.ranks);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(ranks);
    }
}
