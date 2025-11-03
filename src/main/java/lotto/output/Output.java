package lotto.output;

import lotto.common.Prompt;
import lotto.common.LottoRank;
import lotto.domain.Lotto;

import java.util.List;
import java.util.Map;

public class Output {

    private Output() {
    }

    public static void printPurchasedLottoCount(int lottoCount) {
        System.out.println(Prompt.getLottoPurchaseMessage(lottoCount));
    }

    public static void printPurchasedLottoNumbersASC(List<Lotto> lottos) {
        lottos.stream()
                .map(Lotto::getNumbers)
                .map(numbers -> numbers.stream().sorted().toList())
                .forEach(System.out::println);
    }

    public static void printLottoStatistics(Map<LottoRank, Integer> statistics) {
        System.out.println(Prompt.OUTPUT_LOTTO_STATISTICS.getMessage());

        System.out.println(Prompt.OUTPUT_LOTTO_STATISTICS_FIFTH.getMessage().formatted(statistics.get(LottoRank.FIFTH)));
        System.out.println(Prompt.OUTPUT_LOTTO_STATISTICS_FOURTH.getMessage().formatted(statistics.get(LottoRank.FOURTH)));
        System.out.println(Prompt.OUTPUT_LOTTO_STATISTICS_THIRD.getMessage().formatted(statistics.get(LottoRank.THIRD)));
        System.out.println(Prompt.OUTPUT_LOTTO_STATISTICS_SECOND.getMessage().formatted(statistics.get(LottoRank.SECOND)));
        System.out.println(Prompt.OUTPUT_LOTTO_STATISTICS_FIRST.getMessage().formatted(statistics.get(LottoRank.FIRST)));

    }

    public static void printLottoProfitRate(double profitRate) {
        System.out.println(Prompt.getLottoProfitRateMessage(profitRate));
    }
}
