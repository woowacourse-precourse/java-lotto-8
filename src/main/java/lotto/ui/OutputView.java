package lotto.ui;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {

    public OutputView() {
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printPurchaseQuantity(int quantity) {
        System.out.printf("%n%d개를 구매했습니다.%n", quantity);
    }

    public void printPurchaseLottos(List<Lotto> Lottos) {
        Lottos.forEach((lotto) -> {
            System.out.println(lotto.toString());
        });
    }

    public void printDrawResults(Map<Rank, Long> lottoResults) {
        System.out.println("당첨 통계\n---");

        lottoResults.forEach((rank, rankCount) -> {
            System.out.printf(rank.getWinningMassage(), rankCount);
        });
    }

    public void printLottoRateOfReturn(double LottoRateOfReturn) {
        System.out.printf("총 수익률은 %.1f%%입니다.", LottoRateOfReturn);
    }
}
