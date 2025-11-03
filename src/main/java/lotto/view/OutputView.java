package lotto.view;

import static lotto.global.StringFormats.FORMAT_FIFTH_PRIZE;
import static lotto.global.StringFormats.FORMAT_FIRST_PRIZE;
import static lotto.global.StringFormats.FORMAT_FOURTH_PRIZE;
import static lotto.global.StringFormats.FORMAT_LOTTO_COUNT;
import static lotto.global.StringFormats.FORMAT_SECOND_PRIZE;
import static lotto.global.StringFormats.FORMAT_THIRD_PRIZE;
import static lotto.global.StringFormats.FORMAT_TOTAL_PROFIT_RATE;
import static lotto.global.StringFormats.MESSAGE_LOTTO_STATISTICS;
import static lotto.global.StringFormats.QUERY_FOR_BONUS_NUMBER;
import static lotto.global.StringFormats.QUERY_FOR_PRIZE_NUMBERS;
import static lotto.global.StringFormats.QUERY_FOR_PURCHASE_AMOUNT;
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
        System.out.printf(FORMAT_LOTTO_COUNT, lottoCount);
    }

    public void printLottoStatistics(Map<LottoRank, Integer> lottoStatistics) {
        System.out.println();
        System.out.printf(MESSAGE_LOTTO_STATISTICS);
        System.out.printf(FORMAT_FIFTH_PRIZE, lottoStatistics.getOrDefault(FIFTH_PRIZE, 0));
        System.out.printf(FORMAT_FOURTH_PRIZE, lottoStatistics.getOrDefault(FOURTH_PRIZE, 0));
        System.out.printf(FORMAT_THIRD_PRIZE, lottoStatistics.getOrDefault(THIRD_PRIZE, 0));
        System.out.printf(FORMAT_SECOND_PRIZE, lottoStatistics.getOrDefault(SECOND_PRIZE, 0));
        System.out.printf(FORMAT_FIRST_PRIZE, lottoStatistics.getOrDefault(FIRST_PRIZE, 0));
    }

    public void printTotalProfitRate(double totalProfitRate) {
        System.out.printf(FORMAT_TOTAL_PROFIT_RATE, totalProfitRate);
    }
}
