package lotto.view;

import lotto.constants.LottoRank;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;

import java.util.List;
import java.util.Map;

public class LottoOutputView {
    private static final String LOTTO_QUANTITY_MESSAGE = "%d개를 구매했습니다.";
    private static final String LOTTO_RESULT_PREFIX = "당첨 통계\n---";
    private static final String LOTTO_RANK_MATCH_MESSAGE = "%s - %d개";
    private static final String LOTTO_RETURN_RATE_MESSAGE = "총 수익률은 %s%%입니다.";

    public void printLottos(List<Lotto> lottos) {
        printMessage(LOTTO_QUANTITY_MESSAGE, lottos.size());
        for (Lotto lotto : lottos) {
            printMessage(lotto.toString());
        }
    }

    public void printLottoResult(LottoResult result) {
        printMessage(LOTTO_RESULT_PREFIX);

        Map<LottoRank, Integer> lottoRankMatchResult = result.lottoRankMatchResult();
        for (LottoRank lottoRank : lottoRankMatchResult.keySet()) {
            printMessage(LOTTO_RANK_MATCH_MESSAGE,
                    lottoRank.toString(), lottoRankMatchResult.get(lottoRank)
            );
        }

        printMessage(LOTTO_RETURN_RATE_MESSAGE, result.returnRate());
    }

    private void printMessage(String message, Object... args) {
        System.out.printf((message) + "\n", args);
    }
}
