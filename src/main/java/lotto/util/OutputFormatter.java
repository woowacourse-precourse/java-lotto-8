package lotto.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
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
    private static final String LOTTO_OUTPUT_FORMAT = "[%s]";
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
        String numbers = String.join(", ", lotto.toStringList());
        return String.format(LOTTO_OUTPUT_FORMAT, numbers);

    }

    public String formatResult(LottoResult lottoResult, PurchaseAmount purchaseAmount) {
        String prizeLines = formatPrizeLines(lottoResult);
        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);
        return String.format(RESULT_FORMAT, prizeLines, profitRate);
    }

    public String formatPrizeLines(LottoResult lottoResult) {
        return lottoResult.getPrizeStatistic().stream()
                   .map(ps -> formatPrizeLine(ps.prize(), ps.count()))
                   .collect(Collectors.joining("\n"));
    }

    private String formatPrizeLine(Prize prize, int count) {
        return String.format(PRIZE_LINE_FORMAT, prize.getDescription(), prize.getPrizeAmount(), count);
    }

    public String formatError(String message) {
        return ERROR_MESSAGE + message;
    }
}
