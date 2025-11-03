package lotto.view;

import lotto.model.Lotto;
import lotto.model.MatchCount;
import lotto.model.StatisticsDto;

import java.util.List;

import static lotto.model.LottoConstant.LOTTO_DELIMITER;


public class OutputView {
    private static final String LOTTO_START_SIGN = "[";
    private static final String LOTTO_END_SIGN = "]";

    public void outputLottoAmount(int lottoAmount) {
        System.out.println();
        System.out.println(lottoAmount + "개를 구매했습니다.");
    }

    public void outputPurchaseLottos(List<Lotto> lottoRepository) {
        for (Lotto lotto : lottoRepository) {
            outputPurchaseLotto(lotto.getNumbers());
        }
    }

    private void outputPurchaseLotto(List<Integer> numbers) {
        System.out.print(LOTTO_START_SIGN);
        for (int i = 0; i < numbers.size(); i++) {
            System.out.print(numbers.get(i));
            outputDelimiter(i, numbers.size());
        }
        System.out.println(LOTTO_END_SIGN);
    }

    private void outputDelimiter(int i, int numberSize) {
        if (i < numberSize - 1) {
            System.out.print(LOTTO_DELIMITER + " ");
        }
    }

    public void outputStatistics(List<StatisticsDto> statistics, double profitRate) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        for (StatisticsDto dto : statistics) {
            printStatistic(dto);
        }
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }

    private void printStatistic(StatisticsDto dto) {
        MatchCount match = dto.matchCount();
        if (match == MatchCount.NONE) return;

        String message = formatStatisticMessage(match, dto.amount());
        System.out.println(message);
    }

    private String formatStatisticMessage(MatchCount match, int count) {
        String base = match.getMatchCount() + "개 일치 (" + String.format("%,d원", match.getPrize()) + ")";
        if (match == MatchCount.FIVE_WITH_BONUS) {
            base = "5개 일치, 보너스 볼 일치 (" + String.format("%,d원", match.getPrize()) + ")";
        }
        return base + " - " + count + "개";
    }
}
