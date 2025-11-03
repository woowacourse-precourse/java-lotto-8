package lotto.presentation.view;

import lotto.application.message.GuideMessage;
import lotto.domain.model.LottoResult;
import lotto.domain.model.PurchasedLotto;
import lotto.domain.model.RankRule;
import lotto.presentation.util.LottoParser;

public class LottoOutputView {

    public static void printPurchasedLottos(PurchasedLotto purchasedLotto) {
        System.out.println(purchasedLotto.ticketCount() + GuideMessage.PURCHASE_TICKET_AMOUNT.getMessage());
        purchasedLotto.lottos().forEach(numbers ->
                System.out.println(numbers)
        );

        // 공백 추가
        System.out.println();
    }

    public static void printStatistics(LottoResult result) {
        System.out.println("당첨 통계");
        System.out.println("---");

        // 등수 순서대로 출력
        printRank(result, RankRule.FIFTH, "3개 일치", false);
        printRank(result, RankRule.FOURTH, "4개 일치", false);
        printRank(result, RankRule.THIRD, "5개 일치", false);
        printRank(result, RankRule.SECOND, "5개 일치, 보너스 볼 일치", true);
        printRank(result, RankRule.FIRST, "6개 일치", false);

        System.out.printf("총 수익률은 %.2f%%입니다.%n", result.getProfitRate());
    }

    private static void printRank(LottoResult result, RankRule rank, String label, boolean hasBonus) {
        int count = result.getRankCounts().get((long) rank.getPrize());
        System.out.printf("%s (%s원) - %d개%n", label, LottoParser.formatPrize(rank.getPrize()), count);
    }



}
