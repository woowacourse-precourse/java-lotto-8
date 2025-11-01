package lotto.view;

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
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void queryForPrizeNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void queryForBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printLottoNumbers(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void printLottoCount(int lottoCount) {
        System.out.println(lottoCount + "개를 구매했습니다.");
    }

    public void printLottoStatistics(Map<LottoRank, Integer> lottoStatistics) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개%n", lottoStatistics.getOrDefault(FIFTH_PRIZE, 0));
        System.out.printf("4개 일치 (50,000원) - %d개%n", lottoStatistics.getOrDefault(FOURTH_PRIZE, 0));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", lottoStatistics.getOrDefault(THIRD_PRIZE, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", lottoStatistics.getOrDefault(SECOND_PRIZE, 0));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", lottoStatistics.getOrDefault(FIRST_PRIZE, 0));
    }

    public void printTotalProfitRate(double totalProfitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.", totalProfitRate);
    }
}
