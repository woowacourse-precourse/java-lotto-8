package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.dto.RankResultDTO;
import lotto.dto.StatisticsDTO;

public class OutputView {
    private static final String PURCHASED_LOTTO_COUNT_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계\n---";
    private static final String STATISTICS_RESULT_FORMAT = "%s - %d개%n";
    private static final String RATE_OF_RETURN_MESSAGE = "총 수익률은 %.1f%%입니다.";

    public void printPurchasedLottos(Lottos lottos) {
        printNewLine();
        System.out.printf(PURCHASED_LOTTO_COUNT_MESSAGE, lottos.size());
        printNewLine();
        printLottoNumbers(lottos);
        printNewLine();
    }

    private void printLottoNumbers(Lottos lottos) {
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
    }

    private void printNewLine() {
        System.out.println();
    }

    public void printStatistics(StatisticsDTO dto) {
        printNewLine();
        System.out.println(STATISTICS_HEADER);

        for (RankResultDTO line : dto.getRankResultDTOList()) {
            System.out.printf(STATISTICS_RESULT_FORMAT, line.getDescription(), line.getCount());
        }

        double roundedRate = roundToOneDecimal(dto.getRateOfReturn());
        System.out.printf(RATE_OF_RETURN_MESSAGE, roundedRate);
    }

    private double roundToOneDecimal(double number) {
        return Math.round(number * 10) / 10.0;
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}
