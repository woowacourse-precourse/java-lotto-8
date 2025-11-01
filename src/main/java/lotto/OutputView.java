package lotto;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottoCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            printSingleLotto(lotto);
        }
    }

    private void printSingleLotto(Lotto lotto) {
        List<Integer> sortedNumbers = lotto.getSortedNumbers();
        System.out.println(sortedNumbers);
    }

    public void printStatistics(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        
        Map<WinningRank, Integer> statistics = result.getStatistics();
        
        // 5등부터 1등까지 순서대로 출력
        printRankStatistics(WinningRank.FIFTH, statistics.get(WinningRank.FIFTH));
        printRankStatistics(WinningRank.FOURTH, statistics.get(WinningRank.FOURTH));
        printRankStatistics(WinningRank.THIRD, statistics.get(WinningRank.THIRD));
        printRankStatistics(WinningRank.SECOND, statistics.get(WinningRank.SECOND));
        printRankStatistics(WinningRank.FIRST, statistics.get(WinningRank.FIRST));
    }

    private void printRankStatistics(WinningRank rank, int lottoCount) {
        String message = getRankMessage(rank);
        System.out.println(message + " - " + lottoCount + "개");
    }

    // 당첨 등수에 따른 출력 메시지 반환
    private String getRankMessage(WinningRank rank) {
        if (rank == WinningRank.FIRST) {
            return getFirstRankMessage();
        }
        if (rank == WinningRank.SECOND) {
            return getSecondRankMessage();
        }
        if (rank == WinningRank.THIRD) {
            return getThirdRankMessage();
        }
        if (rank == WinningRank.FOURTH) {
            return getFourthRankMessage();
        }
        if (rank == WinningRank.FIFTH) {
            return getFifthRankMessage();
        }
        return "";
    }
    
    private String getFirstRankMessage() {
        return "6개 일치 (2,000,000,000원)";
    }
    
    private String getSecondRankMessage() {
        return "5개 일치, 보너스 볼 일치 (30,000,000원)";
    }
    
    private String getThirdRankMessage() {
        return "5개 일치 (1,500,000원)";
    }
    
    private String getFourthRankMessage() {
        return "4개 일치 (50,000원)";
    }
    
    private String getFifthRankMessage() {
        return "3개 일치 (5,000원)";
    }

    public void printProfitRate(double profitRate) {
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}