package lotto.view;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoReward;

public class OutputView {
    private static final String PRINT_PURCHASE_COUNT_MESSAGE = "\n%d개를 구매했습니다.\n";
    private static final String PRINT_LOTTO_STATISTICS_MESSAGE = "\n당첨 통계\n---";
    private static final String PRINT_LOTTO_RESULT_MESSAGE = "%d개 일치 (%,d원) - %d개\n";
    private static final String PRINT_LOTTO_SECOND_RESULT_MESSAGE = "%d개 일치, 보너스 볼 일치 (%,d원) - %d개\n";
    private static final String PRINT_LOTTO_PROFIT_MESSAGE = "총 수익률은 %.1f%%입니다.";

    public static void printPurchaseCount(int purchaseCount) {
        System.out.printf(PRINT_PURCHASE_COUNT_MESSAGE, purchaseCount);
    }

    public static void printLottoNumbers(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            printLottoNumber(lotto.getNumbers());
        }
        System.out.println();
    }

    private static void printLottoNumber(List<LottoNumber> lottoNumbers) {
        List<Integer> sortedNumbers = lottoNumbers.stream()
                .map(LottoNumber::getNumber)
                .sorted()
                .toList();
        System.out.println(sortedNumbers);
    }

    public static void printLottoStatistics(Map<LottoReward, Integer> lottoResult) {
        System.out.println(PRINT_LOTTO_STATISTICS_MESSAGE);
        printLottoRewards(lottoResult);
    }

    private static void printLottoRewards(Map<LottoReward, Integer> lottoResult) {
        List<LottoReward> lottoRewards = Arrays.asList(LottoReward.values());
        for (LottoReward lottoReward : lottoRewards) {
            printLottoRewardWithCount(lottoReward, lottoResult.get(lottoReward));
        }
    }

    private static void printLottoRewardWithCount(LottoReward lottoReward, int count) {
        if (lottoReward.equals(LottoReward.NONE)) {
            return;
        }
        if (lottoReward.equals(LottoReward.SECOND)) {
            System.out.printf(PRINT_LOTTO_SECOND_RESULT_MESSAGE, lottoReward.getMatchCount(),
                    lottoReward.getPrizeMoney(),
                    count);
            return;
        }
        System.out.printf(PRINT_LOTTO_RESULT_MESSAGE, lottoReward.getMatchCount(), lottoReward.getPrizeMoney(), count);
    }

    public static void printLottoProfit(double lottoProfit) {
        System.out.printf(PRINT_LOTTO_PROFIT_MESSAGE, lottoProfit);
    }
}
