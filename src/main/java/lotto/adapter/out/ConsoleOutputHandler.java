package lotto.adapter.out;

import lotto.application.required.OutputHandler;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.PayAmount;

import java.util.List;
import java.util.stream.Collectors;

import static lotto.domain.Prize.*;

public class ConsoleOutputHandler implements OutputHandler {
    public void showPurchasedLotteries(List<Lotto> allLottos){
        System.out.println("\n" + allLottos.size() + "개를 구매했습니다.");
        for (Lotto lotto: allLottos) {
            String output_one = lotto.getNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            System.out.println("[" + output_one + "]");
        }
    }

    public void showResult(LottoResult result, PayAmount payAmount) {
        System.out.println("\n당첨 통계\n---");
        System.out.println("3개 일치 (" + fifth.getPrintablePrize() + "원) - " + result.getValue(fifth) +"개");
        System.out.println("4개 일치 (" + forth.getPrintablePrize() + "원) - " + result.getValue(forth) +"개");
        System.out.println("5개 일치 (" + third.getPrintablePrize() + "원) - " + result.getValue(third) +"개");
        System.out.println("5개 일치, 보너스 볼 일치 (" + second.getPrintablePrize() + "원) - " + result.getValue(second) +"개");
        System.out.println("6개 일치 (" + first.getPrintablePrize() + "원) - " + result.getValue(first) +"개");
        Double rate = result.calculateEarningsRate(payAmount);
        System.out.println("총 수익률은 "+ String.format("%.1f", rate) +"%입니다.");
    }
}
