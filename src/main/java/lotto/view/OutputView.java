package lotto.view;

import lotto.domain.*;

import java.util.List;

public class OutputView {
    private final String LOTTO_PURCHASE_COUNT_MESSAGE = "개를 구매했습니다.";
    private final String WINNING_RESULT_OUTPUT_MESSAGE = "당첨 통계";
    private final String DIVIDER ="---";
    private final String DASH = " - ";
    private final String WINNING_COUNT = "개";


    public void printPurchaseLottoList(LottoGenerator lottoGenerator){
        List<Lotto> lottoNumbers = lottoGenerator.getLottoNumbers();
        System.out.println("\n" + lottoNumbers.size() + LOTTO_PURCHASE_COUNT_MESSAGE);
        for(Lotto lotto : lottoNumbers){
            System.out.println(lotto.toString());
        }
    }

    public void printWinningResult (LottoStatistics stats, int price){
        System.out.println("\n" + WINNING_RESULT_OUTPUT_MESSAGE + "\n" + DIVIDER);

        for (WinningResult result : WinningResult.statisticsOrder()) {
            String description = result.getDescription(); // 예: "3개 일치 (5,000원)"
            int count = stats.getCount(result);      // 해당 등수 개수
            System.out.println(description + DASH + count + WINNING_COUNT);
        }

        long totalPrize = 0L;
        for (WinningResult result : WinningResult.statisticsOrder()) {
            int count = stats.getCount(result);
            totalPrize += (long) result.getPrice() * count;
        }

        double profitRate = (double) totalPrize / price * 100.0;

        profitRate = Math.round(profitRate * 10) / 10.0;

        System.out.printf("총 수익률은 %.1f%%입니다.", profitRate);
    }
}
