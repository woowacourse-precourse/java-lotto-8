package lotto.io;

import lotto.domain.Lotto;
import lotto.domain.WinningGrade;
import lotto.domain.WinningResult;
import lotto.util.LottoConstant;

import java.util.List;

public class OutputWriter {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printLottos(List<Lotto> lottos) {
        System.out.println(String.format(LottoConstant.MESSAGE_PURCHASE_RESULT, lottos.size()));
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(WinningResult result) {
        System.out.println(LottoConstant.MESSAGE_RESULT_STATISTICS);
        printWinningDetail(result, WinningGrade.FIFTH);
        printWinningDetail(result, WinningGrade.FOURTH);
        printWinningDetail(result, WinningGrade.THIRD);
        printWinningDetail(result, WinningGrade.SECOND);
        printWinningDetail(result, WinningGrade.FIRST);
    }

    private void printWinningDetail(WinningResult winningResult, WinningGrade grade) {
        String description = grade.getDescription();
        long prize = grade.getPrize();
        int count = winningResult.getCount(grade);
        System.out.println(String.format(LottoConstant.MESSAGE_RANK_STATISTICS, description, prize, count));
    }

    public void printProfitRate(double profitRate) {
        String formattedProfitRate = formatProfitRate(profitRate);
        System.out.println(String.format(LottoConstant.MESSAGE_FINAL_RESULT, formattedProfitRate));
    }

    private String formatProfitRate(double profitRate) {
        if (profitRate == (long) profitRate) {
            return String.valueOf((long) profitRate);
        }
        String formatted = String.format("%.1f", profitRate);
        return formatted.replaceAll("\\.0+$", "");
    }
}
