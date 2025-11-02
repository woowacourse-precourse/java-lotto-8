package lotto.domain;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public enum Rank {
    ZERO_MATCH(0, 0L, "0"),
    ONE_MATCH(0, 0L, "0"),
    TWO_MATCH(0, 0L, "0"),
    THREE_MATCH(3, 5000L, "3개 일치 (5,000원)"),
    FOUR_MATCH(4, 50000L, "4개 일치 (50,000원)"),
    FIVE_MATCH(5, 1500000L, "5개 일치 (1,500,000원)"),
    SIX_MATCH(6, 2000000000L, "6개 일치 (2,000,000,000원)"),
    FIVE_AND_BONUS_MATCH(5, 30000000L, "5개 일치, 보너스 볼 일치 (30,000,000원)");


    final private int count;
    final private long prize;
    final private String presentPrize;

    Rank(int count, long prize, String presentPrize) {
        this.count = count;
        this.prize = prize;
        this.presentPrize = presentPrize;
    }

    public static Rank of(int matchCount, boolean hasBonus){
        if(matchCount == 5 && hasBonus) return FIVE_AND_BONUS_MATCH;
        if(matchCount == 6){
            return SIX_MATCH;
        } if(matchCount == 5){
            return FIVE_MATCH;
        } if(matchCount == 4){
            return FOUR_MATCH;
        } if(matchCount == 3){
            return THREE_MATCH;
        } if(matchCount == 2){
            return TWO_MATCH;
        } if(matchCount == 1){
            return ONE_MATCH;
        }
        return ZERO_MATCH;
    }

    public int getCount() {
        return count;
    }

    public long getPrize() {
        return prize;
    }

    public String getPresentPrize() {
        return presentPrize;
    }

    public static List<Rank> sortRank() {
        Rank[] ranks = Rank.values();
        Arrays.sort(ranks, Comparator.comparingLong(Rank::getPrize));
        return Arrays.stream(ranks).filter(rank -> rank.getPrize() != 0).toList();
    }
}
