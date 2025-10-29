package lotto.util;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Prize;
import lotto.domain.PurchaseAmount;

public class OutputFormatter {

    private static final String ERROR_MESSAGE = "[ERROR] ";
    private static final String PURCHASE_LOTTO_NUMBER = "%s개를 구매했습니다.";
    private static final String LEFT_SQUARE_BRACKETS = "[";
    private static final String RIGHT_SQUARE_BRACKETS = "]";
    private static final String PRIZE_LINE_FORMAT = "%s (%,d원) - %d개";
    private static final String RESULT_FORMAT = "당첨 통계\n---\n%s\n총 수익률은 %.1f%%입니다.";

    public String formatPurchaseLottoCount(int count) {
        return String.format(PURCHASE_LOTTO_NUMBER, count);
    }

    public String formatGeneratedLottos(Lottos lottos) {
        return lottos.getLottos()
                     .stream()
                     .map(this::formatGeneratedLotto)
                     .collect(Collectors.joining("\n"));
    }

    private String formatGeneratedLotto(Lotto lotto) {
        return lotto.getLotto().stream()
                    .sorted()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", ", LEFT_SQUARE_BRACKETS, RIGHT_SQUARE_BRACKETS));
    }

    public String formatResult(LottoResult lottoResult, PurchaseAmount purchaseAmount) {
        Map<Prize, Integer> prizeCount = lottoResult.getPrizeCount();
        Prize[] prizes = {Prize.FIFTH, Prize.FOURTH, Prize.THIRD, Prize.SECOND, Prize.FIRST};
        String prizeLines = Arrays.stream(prizes)
                                  .map(prize -> {
                                      int count = prizeCount.getOrDefault(prize, 0);
                                      return formatPrizeLine(prize, count);
                                  })
                                  .collect(Collectors.joining("\n"));
        int totalPrize = lottoResult.calculateTotalPrize();
        double profitRate = (double) totalPrize / purchaseAmount.getPurchaseAmount() * 100;

        return String.format(RESULT_FORMAT, prizeLines, profitRate);
    }

    private String formatPrizeLine(Prize prize, int count) {
        return String.format(PRIZE_LINE_FORMAT, prize.getDescription(), prize.getPrizeAmount(), count);
    }

    public String formatError(String message) {
        return ERROR_MESSAGE + message;
    }
}
