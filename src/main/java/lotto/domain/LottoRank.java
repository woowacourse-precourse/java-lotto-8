package lotto.domain;

import java.util.Arrays;
import java.util.Optional;

public enum LottoRank {

    FIFTH(3, 5_000, false, "3개 일치"),
    FOURTH(4, 50_000, false, "4개 일치"),
    THIRD(5, 1_500_000, false, "5개 일치"),
    SECOND(5, 30_000_000, true, "5개 일치, 보너스 볼 일치"),
    FIRST(6, 2_000_000_000, false, "6개 일치");

    private final int matchCount;
    private final long price;
    private final boolean hasBonus;
    private final String description;

    LottoRank(int matchCount, long  price, boolean hasBonus, String description) {
        this.matchCount = matchCount;
        this.price = price;
        this.hasBonus = hasBonus;
        this.description = description;
    }

    public static Optional<LottoRank> findBy(int matchCount, boolean hasBonus) {
        if (matchCount != 5) {
            return Arrays.stream(values())
                    .filter(rank -> rank.matchCount == matchCount)
                    .findFirst();
        }
        if (hasBonus) {
            return Optional.of(SECOND);
        }
        return Optional.of(THIRD);
    }

    public long getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }
}
