package lotto.view;

import lotto.Lotto;
import lotto.LottoNumber;
import lotto.reward.RewardCondition;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class OutputView {

    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            lotto.getNumbers().sort(Comparator.comparingInt(LottoNumber::getNumber));
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public static void printStatistics(Map<RewardCondition, Integer> result, double profitRate) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개%n", result.getOrDefault(RewardCondition.FIFTH, 0));
        System.out.printf("4개 일치 (50,000원) - %d개%n", result.getOrDefault(RewardCondition.FOURTH, 0));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", result.getOrDefault(RewardCondition.THIRD, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", result.getOrDefault(RewardCondition.SECOND, 0));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", result.getOrDefault(RewardCondition.FIRST, 0));
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }
}
