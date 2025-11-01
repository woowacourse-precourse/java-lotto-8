package lotto.view;

import static lotto.global.StringFormats.FIFTH_PRIZE_FORMAT;
import static lotto.global.StringFormats.FIRST_PRIZE_FORMAT;
import static lotto.global.StringFormats.FOURTH_PRIZE_FORMAT;
import static lotto.global.StringFormats.LOTTO_COUNT_FORMAT;
import static lotto.global.StringFormats.LOTTO_STATISTICS_MESSAGE;
import static lotto.global.StringFormats.QUERY_FOR_BONUS_NUMBER;
import static lotto.global.StringFormats.QUERY_FOR_PRIZE_NUMBERS;
import static lotto.global.StringFormats.QUERY_FOR_PURCHASE_AMOUNT;
import static lotto.global.StringFormats.SECOND_PRIZE_FORMAT;
import static lotto.global.StringFormats.THIRD_PRIZE_FORMAT;
import static lotto.global.StringFormats.TOTAL_PROFIT_RATE_FORMAT;
import static lotto.model.LottoRank.FIFTH_PRIZE;
import static lotto.model.LottoRank.FIRST_PRIZE;
import static lotto.model.LottoRank.FOURTH_PRIZE;
import static lotto.model.LottoRank.SECOND_PRIZE;
import static lotto.model.LottoRank.THIRD_PRIZE;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoRank;

public class OutputView {

    public void queryForLottoPurchase() {
        System.out.println(QUERY_FOR_PURCHASE_AMOUNT);
    }

    public void queryForPrizeNumbers() {
        System.out.println();
        System.out.println(QUERY_FOR_PRIZE_NUMBERS);
    }

    public void queryForBonusNumber() {
        System.out.println();
        System.out.println(QUERY_FOR_BONUS_NUMBER);
    }

    public void printLottoNumbers(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void printLottoCount(int lottoCount) {
        System.out.println();
        System.out.printf(LOTTO_COUNT_FORMAT, lottoCount);
    }

    public void printLottoStatistics(Map<LottoRank, Integer> lottoStatistics) {
        System.out.println();
        System.out.printf(LOTTO_STATISTICS_MESSAGE);
        System.out.printf(FIFTH_PRIZE_FORMAT, lottoStatistics.getOrDefault(FIFTH_PRIZE, 0));
        System.out.printf(FOURTH_PRIZE_FORMAT, lottoStatistics.getOrDefault(FOURTH_PRIZE, 0));
        System.out.printf(THIRD_PRIZE_FORMAT, lottoStatistics.getOrDefault(THIRD_PRIZE, 0));
        System.out.printf(SECOND_PRIZE_FORMAT, lottoStatistics.getOrDefault(SECOND_PRIZE, 0));
        System.out.printf(FIRST_PRIZE_FORMAT, lottoStatistics.getOrDefault(FIRST_PRIZE, 0));
    }

    public void printTotalProfitRate(double totalProfitRate) {
        System.out.printf(TOTAL_PROFIT_RATE_FORMAT, totalProfitRate);
    }
}
