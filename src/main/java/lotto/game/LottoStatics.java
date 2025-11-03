package lotto.game;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import lotto.error.GameException;
import lotto.lotto.LottoRank;
import lotto.error.ErrorCode;

public class LottoStatics {

    private final Map<LottoRank, Long> lottoBundleData;
    private final Money purchaseAmount;

    public LottoStatics(Map<LottoRank, Long> lottoBundleData, Money purchaseAmount) {
        validate(lottoBundleData);
        this.lottoBundleData = new HashMap<>(lottoBundleData);
        this.purchaseAmount = purchaseAmount;
    }

    public Double calculateProfitRatio() {
        return calculateTotalPrize()
                .calculateProfitRatio(purchaseAmount);
    }

    private Money calculateTotalPrize() {
        return lottoBundleData.entrySet()
                .stream()
                .map(this::calculateTotalPrizeByRank)
                .reduce(new Money(0L), Money::add);
    }

    private Money calculateTotalPrizeByRank(Entry<LottoRank, Long> lottoRankCountEntry) {
        Money prize = lottoRankCountEntry.getKey()
                .getPrize();
        Long count = lottoRankCountEntry.getValue();

        return  prize.multiply(count);
    }

    private void validate(Map<LottoRank, Long> lottoBundleData) {
        if(lottoBundleData.isEmpty()) {
            throw new GameException(ErrorCode.NOT_FOUND_DATA);
        }
    }

}
