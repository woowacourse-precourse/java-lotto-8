package lotto.view;

import lotto.dto.LottoDTO;
import lotto.dto.LottosDTO;
import lotto.dto.StatisticsDTO;
import lotto.dto.StatisticsRowDTO;

public class OutputView {
    private static final String NEW_LINE = "\n";
    private static final String PURCHASED_COUNT_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String PROFIT_RATE_MESSAGE_FORMAT = "총 수익률은 %,.1f%%입니다.";
    private static final String STATISTICS_FORMAT = "%d개 일치%s (%,d원) - %d개";
    private static final String BONUS_MATCH_MESSAGE = ", 보너스 볼 일치";


    public void printPurchasedLottos(LottosDTO lottosDTO) {
        System.out.println(NEW_LINE + String.format(PURCHASED_COUNT_MESSAGE, lottosDTO.count()));
        for (LottoDTO lottoDTO : lottosDTO.lottos()) {
            System.out.println(lottoDTO.numbers().toString());
        }
    }

    public void printStatistics(StatisticsDTO statisticsDTO) {
        System.out.println(STATISTICS_HEADER);

        for (StatisticsRowDTO row : statisticsDTO.rows()) {
            System.out.println(formatRankResult(row));
        }

        printProfitRate(statisticsDTO.profitRate());
    }

    private String formatRankResult(StatisticsRowDTO row) {
        String bonusMessage = "";
        if (row.hasBonus()) {
            bonusMessage = BONUS_MATCH_MESSAGE;
        }

        return String.format(STATISTICS_FORMAT,
                row.matchCount(),
                bonusMessage,
                row.prizeMoney(),
                row.count());
    }

    private void printProfitRate(double profitRate) {
        System.out.printf((PROFIT_RATE_MESSAGE_FORMAT) + "%n", profitRate);
    }

    public void printError(String message) {
        System.out.println(message);
    }
}

