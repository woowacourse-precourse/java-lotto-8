package lotto;

import java.util.List;

public class LottoOutputView {
    private static final String PURCHASE_MESSAGE = "개를 구매했습니다.";

    public void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + PURCHASE_MESSAGE);
        for (Lotto lotto : lottos) {
            System.out.println(formatLottoNumbers(lotto));
        }
        System.out.println();
    }

    public String formatLottoNumbers(Lotto lotto) {
        List<Integer> numbers = lotto.getNumbers();
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < numbers.size(); i++) {
            sb.append(numbers.get(i));
            if (i < numbers.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void printResult(LottoResult result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        printRankResult(result, LottoRank.FIFTH);
        printRankResult(result, LottoRank.FOURTH);
        printRankResult(result, LottoRank.THIRD);
        printRankResult(result, LottoRank.SECOND);
        printRankResult(result, LottoRank.FIRST);
        printProfitRate(result);
    }

    private void printRankResult(LottoResult result, LottoRank rank) {
        int count = result.getRankCount(rank);
        String message = formatRankMessage(rank, count);
        System.out.println(message);
    }

    private String formatRankMessage(LottoRank rank, int count) {
        if (rank == LottoRank.FIFTH) {
            return String.format("3개 일치 (%,d원) - %d개", rank.getPrize(), count);
        }
        if (rank == LottoRank.FOURTH) {
            return String.format("4개 일치 (%,d원) - %d개", rank.getPrize(), count);
        }
        if (rank == LottoRank.THIRD) {
            return String.format("5개 일치 (%,d원) - %d개", rank.getPrize(), count);
        }
        if (rank == LottoRank.SECOND) {
            return String.format("5개 일치, 보너스 볼 일치 (%,d원) - %d개", rank.getPrize(), count);
        }
        return String.format("6개 일치 (%,d원) - %d개", rank.getPrize(), count);
    }

    private void printProfitRate(LottoResult result) {
        double profitRate = result.calculateProfitRate();
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", profitRate));
    }
}

