package lotto.view;

import static lotto.model.LottoRank.FIFTH_PLACE;
import static lotto.model.LottoRank.FIRST_PLACE;
import static lotto.model.LottoRank.FOURTH_PLACE;
import static lotto.model.LottoRank.SECOND_PLACE;
import static lotto.model.LottoRank.THIRD_PLACE;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoRank;

public class OutputView {
    private final String purchasedLottoMessage = "개를 구매했습니다.";
    private final String winningResultMessage = "당첨 통계\n---";
    private final String rateOfReturnMessage = "총 수익률은 %.1f%%입니다.";

    public void purchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + purchasedLottoMessage);

        lottos.forEach((lotto -> {
            System.out.println(lotto.get());
        }));
    }

    public void showWinningResult(Map<LottoRank, Integer> lottoResult) {
        System.out.println(winningResultMessage);

        List<LottoRank> lottoRankList = List.of(FIFTH_PLACE, FOURTH_PLACE, THIRD_PLACE, SECOND_PLACE, FIRST_PLACE);

        for (LottoRank rank : lottoRankList) {
            String bonusMessage = "";
            if (rank.getHasBonus()) {
                bonusMessage = ", 보너스 볼 일치";
            }
            if (lottoResult.get(rank) == null) {
                System.out.println(
                        rank.getMatchingCount() + "개 일치" + bonusMessage + " (" + rank.getPrizeToStrong() + "원) - " + 0
                                + "개");
                continue;
            }
            System.out.println(
                    rank.getMatchingCount() + "개 일치" + bonusMessage + " (" + rank.getPrizeToStrong() + "원) - "
                            + lottoResult.get(
                            rank) + "개");
        }
    }

    public void showReturnOfRate(double rate) {
        System.out.printf(rateOfReturnMessage, rate);
    }
}
