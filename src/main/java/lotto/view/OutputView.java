package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;

import java.util.List;
import java.util.Map;

public class OutputView {

    private static final String TOTAL_WINNING = "당첨 통계";
    private static final String TICKET_QUANTITY_MESSAGE = "%s개를 구매했습니다.%n";
    private static final String BOUNDARY = "---";
    private static final String PROFIT_MESSAGE = "총 수익률은 %.1f%%입니다.%n";
    private static final String RESULT_OF_STATISTICS = "%s - %d개%n";

    public void printAutoLottoNumber(List<Lotto> allLottoNumbers, int ticketCount){
        printBlank();
        System.out.printf(TICKET_QUANTITY_MESSAGE, ticketCount);
        allLottoNumbers.stream().forEach(System.out::println);
        printBlank();
    }

    public void printTotalWinningMessage(Map<LottoRank, Integer> result) {
        printBlank();
        printTotalStartMessage();
        printBoundary();
        printStatistics(result);
    }

    public void printProfitMessage(double profitRatio) {
        System.out.printf(PROFIT_MESSAGE, profitRatio);
    }

    private void printTotalStartMessage(){
        System.out.println(TOTAL_WINNING);
    }

    private void printBoundary(){
        System.out.println(BOUNDARY);
    }

    private void printBlank(){
        System.out.println();
    }

    private void printStatistics(Map<LottoRank, Integer> result){
        for (LottoRank rank : LottoRank.values()) {
            if (rank == LottoRank.LOSE) continue;
            System.out.printf(RESULT_OF_STATISTICS, rank.getResultMessage(), result.get(rank));
        }
    }
}