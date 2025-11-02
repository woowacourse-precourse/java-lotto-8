package lotto;

import java.util.*;

public class OutputWriter {

    /**
     * 최종 당첨 통계와 수익률을 출력.
     */
    public void printResult(LottoResult lottoResult) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> results = lottoResult.getResults();

        printRankDetails(results);

        // 최종 수익률 출력
        printProfitRate(lottoResult.calculateProfitRate());
    }

    private void printRankDetails(Map<Rank, Integer> results) {
        // 순서: 3개 일치 (5등) -> 4개 일치 (4등) -> 5개 일치 (3등) -> 5개 + 보너스 (2등) -> 6개 (1등)
        printRankLine(Rank.FIFTH, results.get(Rank.FIFTH));
        printRankLine(Rank.FOURTH, results.get(Rank.FOURTH));
        printRankLine(Rank.THIRD, results.get(Rank.THIRD));
        printRankLine(Rank.SECOND, results.get(Rank.SECOND));
        printRankLine(Rank.FIRST, results.get(Rank.FIRST));
    }

    private void printRankLine(Rank rank, int count) {
        String matchInfo = String.format("%d개 일치 (%s원)",
                rank.getMatchCount(),
                formatMoney(rank.getPrizeMoney()));

        if (rank == Rank.SECOND) {
            matchInfo = String.format("%d개 일치, 보너스 볼 일치 (%s원)",
                    rank.getMatchCount(),
                    formatMoney(rank.getPrizeMoney()));
        }

        System.out.println(String.format("%s - %d개", matchInfo, count));
    }

    private String formatMoney(long amount) {
        return String.format("%,d", amount);
    }

    private void printProfitRate(double profitRate) {
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", profitRate));
    }

    // (Lotto 출력 메서드들은 생략)
    public void printLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");

        for (Lotto lotto : lottos) {
            printLottoNumbers(lotto.getNumbers());
        }
    }

    private void printLottoNumbers(List<Integer> numbers) {
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        System.out.println(sortedNumbers);
    }
}