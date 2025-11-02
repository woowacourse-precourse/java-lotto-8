package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoCheckHistory;
import lotto.dto.LottoResult;
import lotto.dto.PurchaseHistory;
import lotto.model.Calculator;
import lotto.model.LottoRankConverter;

import java.util.List;

public class OutputView {
    private final static String ERROR_PREFIX = "[ERROR]";
    private final static String WINNING_STATUS_PREFIX = "당첨 통계\n---";
    private final static String BONUS_MATCHED_MESSAGE = ", 보너스 볼 일치";

    public static void printError(String message) {
        System.out.printf("%s %s\n", ERROR_PREFIX, message);
    }

    public static void printLottoPurchaseHistory(List<Lotto> lottoList) {
        System.out.printf("%d개를 구매했습니다.\n", lottoList.size());
        lottoList.forEach(OutputView::printLotto);
    }

    private static void printLotto(Lotto lotto) {
        System.out.println(lotto.toString());
    }

    public static void printTotalStatus(PurchaseHistory purchaseHistory, LottoCheckHistory checkHistory) {
        List<Integer> stats = checkHistory.countGroupByRank();

        System.out.println(WINNING_STATUS_PREFIX);
        for (int i = 4; i >= 0; --i) {
            printLottoResultLine(i + 1, stats.get(i));
        }
        int totalRevenue = checkHistory.getTotalRevenue();
        int purchaseAmount = purchaseHistory.amount();
        System.out.printf("총 수익률은 %s입니다.\n", Calculator.toPercentFormat(totalRevenue, purchaseAmount, 1));
    }

    private static void printLottoResultLine(int rank, int count) {
        LottoResult result = LottoRankConverter.getLottoResult(rank);
        System.out.println(createOutputFormat(result, count));
    }

    private static String createOutputFormat(LottoResult result, int count) {
        String bonusMatchMessage = "";
        if (result.matchedWithBonusNumber()) {
            bonusMatchMessage = BONUS_MATCHED_MESSAGE;
        }

        return String.format("%d개 일치%s (%,d원) - %d개",
                result.matchedCount(),
                bonusMatchMessage,
                result.prize(),
                count
        );
    }
}
