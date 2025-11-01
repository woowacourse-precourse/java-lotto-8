package lotto.domain.dto;

import java.util.HashMap;
import lotto.domain.Rank;

public record WinningResult(
        HashMap<Rank, Integer> ranks
) {
}
