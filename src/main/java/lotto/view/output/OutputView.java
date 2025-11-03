package lotto.view.output;

import java.util.List;
import lotto.domain.LottoPrize;
import lotto.domain.Lottos;
import lotto.domain.LottoPrizeResult;

public class OutputView {

    public void printLottoPurchaseAmountPrompt() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printPurchaseLottos(Lottos lottos) {
        System.out.println();
        System.out.println(lottos.count() + "개를 구매했습니다."); // TODO: 몇 개 샀는지 추가
        System.out.println(lottos);
    }

    public void printWinningNumbersPrompt() {
        System.out.println("당첨 번호를 입력해주세요.");
    }

    public void printBonusNumberPrompt() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printWinningResult() {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (LottoPrize lottoPrize : List.of(LottoPrize.values()).reversed()) {
            if(lottoPrize == LottoPrize.NONE) {
                continue;
            }
            LottoPrizeResult result = lottoPrize.result();
            System.out.println(resultToString(result));
        }
        System.out.println(LottoPrize.FIFTH_PRIZE.result());
    }

    private String resultToString(LottoPrizeResult result) {
        StringBuilder builder = new StringBuilder();
        builder.append(result.requiredMatchCount()).append("개 일치");     // 'n개 일치'
        if(result.needBonus()) {
            builder.append(", 보너스 볼 일치");                              // ', 보너스 볼 일치''
        }
        builder.append("(").append(result.reward()).append(")");          // '(...x,xxx원)'  TODO: 단위 구분자 ',' 반영
        builder.append(" - ").append(result.winningCount()).append("개");  // ' - 개'
        return builder.toString();
    }
}
