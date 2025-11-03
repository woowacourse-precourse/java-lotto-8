package lotto.output;

import lotto.common.Prompt;
import lotto.common.LottoRank;
import lotto.domain.Lotto;

import java.util.List;
import java.util.Map;

public class Output {

    public static void printPurchasedLottoCount(int lottoCount){
        System.out.println(Prompt.getLottoPurchaseMessage(lottoCount));
    }

    public static void printPurchasedLottoNumbersASC(List<Lotto> lottos){
        lottos.stream()
                .map(Lotto::getNumbers) // getNumbersAsc 등 정렬된 리스트 반환
                .map(numbers -> numbers.stream().sorted().toList())
                .forEach(System.out::println);
    }

    public static void printLottoStatistics(Map<LottoRank, Integer> statistics){
        // 이거 반복문으로 풀 생각
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개\n", statistics.get(LottoRank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개\n", statistics.get(LottoRank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개\n", statistics.get(LottoRank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n", statistics.get(LottoRank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개\n", statistics.get(LottoRank.FIRST));
    }

    public static void printLottoProfitRate(double profitRate){
        System.out.println(Prompt.getLottoProfitRateMessage(profitRate));
    }
}
