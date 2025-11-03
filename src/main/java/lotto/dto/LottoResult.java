package lotto.dto;

import java.util.List;
import lotto.domain.LottoPrize;

public record LottoResult (
    List<LottoPrize> prize
){

    public static LottoResult create(List<LottoPrize> prize){
        return new  LottoResult(prize);
    }

    public double rateOfReturn(int purchaseAmount) {
        long earn = prize.stream()
            .mapToLong(LottoPrize::getPrice)
            .sum();

        return (double) earn / purchaseAmount * 100.0;
    }

    public long prizeCount(LottoPrize prize) {
        return this.prize.stream()
            .filter(prize::equals)
            .count();
    }

}