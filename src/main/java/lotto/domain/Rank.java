package lotto.domain;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;

public enum Rank {
    FIRST("6개 일치", 2_000_000_000L, (match, bonus) -> match == 6),
    SECOND("5개 일치, 보너스 볼 일치", 30_000_000L, (match, bonus) -> match == 5 && bonus),
    THIRD("5개 일치", 1_500_000L, (match, bonus) -> match == 5 && !bonus),
    FOURTH("4개 일치", 50_000L, (match, bonus) -> match == 4),
    FIFTH("3개 일치", 5_000L, (match, bonus) -> match == 3),
    MISS("낙첨", 0L, (match, bonus) -> match < 3);

    private final String description;
    private final long prizeMoney;
    private final BiPredicate<Integer, Boolean> condition;

    Rank(String description, long prizeMoney, BiPredicate<Integer, Boolean> condition) {
        this.description = description;
        this.prizeMoney = prizeMoney;
        this.condition = condition;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        // else/switch 없이 Enum의 스트림과 Predicate를 사용하여 로직 구현
        return Arrays.stream(values())
                .filter(rank -> rank.condition.test(matchCount, bonusMatch))
                .findFirst()
                .orElse(MISS);
    }

    public static List<Rank> getDisplayRanks() {
        // 출력 요구사항 순서 (5등 -> 1등)
        return List.of(FIFTH, FOURTH, THIRD, SECOND, FIRST);
    }

    public String getDescription() {
        return description;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public String getFormattedPrizeMoney() {
        NumberFormat formatter = NumberFormat.getInstance();
        return formatter.format(prizeMoney);
    }
}