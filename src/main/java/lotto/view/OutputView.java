package lotto.view;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import java.util.Map;
import lotto.domain.LottoPurchaseAmount;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.Ranking;

public class OutputView {

    private static final NumberFormat MONEY = NumberFormat.getInstance(Locale.KOREA);
    private static final DecimalFormat ONE_DECIMAL = new DecimalFormat("#,##0.0");

    private static final String TICKET_BUY_RESULT_FORMAT = "개를 구매했습니다.";
    private static final String WINNING_RESULT_TITLE = "당첨 통계";
    private static final String WINNING_RESULT_CONTOUR = "---";
    private static final String RANK_LINE_FMT = "%s (%s원) - %d개%n";
    private static final String TOTAL_YIELD_FMT     = "총 수익률은 %s%%입니다.%n";

    private static final List<Ranking> ORDER = List.of(
            Ranking.FIFTH, Ranking.FOURTH, Ranking.THIRD, Ranking.SECOND, Ranking.FIRST
    );
    private static final Map<Ranking, String> LABELS = Map.of(
            Ranking.FIFTH,  "3개 일치",
            Ranking.FOURTH, "4개 일치",
            Ranking.THIRD,  "5개 일치",
            Ranking.SECOND, "5개 일치, 보너스 볼 일치",
            Ranking.FIRST,  "6개 일치"
    );

    public void printBuyingLottoQuantity(LottoPurchaseAmount purchaseAmount) {
        System.out.println();
        System.out.println(purchaseAmount.getLottoQuantity() + TICKET_BUY_RESULT_FORMAT);
    }

    public void printLottoTicket(LottoTicket lottoTicket) {
        lottoTicket.getDrawnLotteryNumbers()
                .forEach(System.out::println);
    }

    public void printException(Exception exception) {
        System.out.println(exception.getMessage());
    }

    public void printStatistics(LottoResult lottoResult) {
        printStatisticsHeader();
        for (Ranking ranking : ORDER) {
            System.out.printf(RANK_LINE_FMT,
                    LABELS.get(ranking),
                    MONEY.format(ranking.getPrice()),
                    lottoResult.countOf(ranking)
            );
        }
        System.out.printf(TOTAL_YIELD_FMT, ONE_DECIMAL.format(lottoResult.yieldPercent()));
    }

    public void printStatisticsHeader() {
        System.out.println();
        System.out.println(WINNING_RESULT_TITLE);
        System.out.println(WINNING_RESULT_CONTOUR);
    }
}
