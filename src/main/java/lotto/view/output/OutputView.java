package lotto.view.output;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;
import lotto.domain.LottoPrize;
import lotto.domain.LottoPrizeResult;
import lotto.domain.Lottos;

public class OutputView {

    public void printLottoPurchaseAmountPrompt() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printPurchaseLottos(Lottos lottos) {
        System.out.println();
        System.out.println(lottos.count() + "개를 구매했습니다.");
        System.out.println(lottos);
    }

    public void printWinningNumbersPrompt() {
        System.out.println();
        System.out.println("당첨 번호를 입력해주세요.");
    }

    public void printBonusNumberPrompt() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printWinningResult() {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        for (LottoPrize lottoPrize : List.of(LottoPrize.values()).reversed()) {     // 당첨순위 내림차순 출력
            printPrizeExcludeNone(lottoPrize);
        }
    }

    private void printPrizeExcludeNone(LottoPrize lottoPrize) {
        if (lottoPrize == LottoPrize.NONE) {
            return;
        }
        LottoPrizeResult result = lottoPrize.result();
        printRequiredMatchCount(result);    // "n개 일치"
        printNeedBonus(result);             // ", 보너스 볼 일치"
        printReward(result);                // " (..x,xxx원)"
        printWinningCount(result);          // " - m개"
        System.out.println();
    }

    private void printRequiredMatchCount(LottoPrizeResult result) {
        System.out.printf("%d개 일치", result.requiredMatchCount());
    }

    private void printNeedBonus(LottoPrizeResult result) {
        if (result.needBonus()) {
            System.out.print(", 보너스 볼 일치");
        }
    }

    private void printReward(LottoPrizeResult result) {
        System.out.printf(" (%,d원)", result.reward());
    }

    private void printWinningCount(LottoPrizeResult result) {
        System.out.printf(" - %d개", result.winningCount());
    }

    public void printReturnRate(int purchaseAmount) {
        DecimalFormat format = new DecimalFormat("0.##");   // 최대 소수 2자리, 불필요한 0 제거
        format.setRoundingMode(RoundingMode.HALF_UP);       // 반올림 방식 지정
        format.setGroupingUsed(true);                       // 3자리마다 콤마 설정

        double returnRate = (double) LottoPrize.totalReward() / purchaseAmount * 100;
        System.out.printf("총 수익률은 %s%%입니다.\n", format.format(returnRate));
    }

    public void printErrorMessage(Exception e) {
        System.out.println(e.getMessage());
    }
}
