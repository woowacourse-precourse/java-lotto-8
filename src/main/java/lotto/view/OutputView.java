package lotto.view;

import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.Lotto;

import java.util.*;
import java.util.stream.Collectors;

public class OutputView {

    public static void showLottoResult(int count, List<Lotto> tickets) {
        System.out.println(count + "개를 구매했습니다.");
        tickets.forEach(System.out::println);
    }

    public static void showFinalResult(LottoResult result, double yield) {
        System.out.println("당첨 통계");
        System.out.println("---");

        List<Rank> sortedRanks = Arrays.stream(Rank.values()) // 오름차순 출력
            .filter(rank -> rank != Rank.NONE)
            .sorted(Comparator.comparingInt(Rank::getMatchCount))
            .collect(Collectors.toList());

        for (Rank rank : sortedRanks) {
            String text = formatRank(rank, result.getResults().getOrDefault(rank, 0));
            System.out.println(text);
        }
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }

    private static String formatRank(Rank rank, int count) {
        if (rank == Rank.SECOND) {
            return "5개 일치, 보너스 볼 일치 (" + String.format("%,d", rank.getReward()) + "원) - " + count + "개";
        }
        return rank.getMatchCount() + "개 일치 (" + String.format("%,d", rank.getReward()) + "원) - " + count + "개";
    }
}
