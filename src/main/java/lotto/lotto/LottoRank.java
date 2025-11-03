package lotto.lotto;

import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lotto.game.Money;

public enum LottoRank {

    FIRST(6, List.of(FALSE), new Money(2_000_000_000)),
    SECOND(5, List.of(TRUE), new Money(30_000_000)),
    THIRD(5, List.of(FALSE), new Money(1_500_000)),
    FOURTH(4, List.of(TRUE, FALSE), new Money(50_000)),
    FIFTH(3, List.of(TRUE, FALSE), new Money(5_000)),
    MISS(0, List.of(TRUE, FALSE), new Money(0));

    private final int matchCount;
    private final List<Boolean> BonusMatchConditions;
    private final Money prize;

    LottoRank(
            int matchCount,
            List<Boolean> BonusMatchConditions,
            Money prize
    ) {
        this.matchCount = matchCount;
        this.BonusMatchConditions = new ArrayList<>(BonusMatchConditions);
        this.prize = prize;
    }

    public static LottoRank of(int matchCount, boolean isBonus) {
        return Arrays.stream(LottoRank.values())
                .filter(lottoRank ->
                        lottoRank.matchCount == matchCount &&
                        lottoRank.BonusMatchConditions.contains(isBonus)
                )
                .findAny()
                .orElse(MISS);
    }

    public int getMatchCount() {
        return matchCount;
    }

    public Money getPrize() {
        return prize;
    }

    @Override
    public String toString() {
        String matchBonus = "";
        if(BonusMatchConditions.contains(TRUE) && !BonusMatchConditions.contains(FALSE)) {
            matchBonus = ", 보너스 볼 일치";
        }

        return String.format("%d개 일치%s (%s원)",
                this.getMatchCount(),
                matchBonus,
                this.getPrize()
        );
    }

}
