package lotto.view;

import lotto.service.Lotto;
import lotto.service.LottoResult;

import java.util.List;
import java.util.Map;

public class OutputView {
    static void printBuyAmountRequest() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    static void printWinningNumberRequest() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    static void printBonusNumberRequest() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public static void printBuyAmount(int amount) {
        System.out.println(String.format("%d개를 구매했습니다.", amount));
    }

    public static void printLottoNumber(List<Integer> lottoNumber) {
        System.out.println(lottoNumber.toString());
    }

    public static void printLottoNumbers(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            printLottoNumber(lotto.getNumbers());
        }
    }

    private static void printLottoResult(Map.Entry<LottoResult, Integer> lottoResultEntry) {
        LottoResult lottoResult = lottoResultEntry.getKey();
        if (lottoResult.getBonusMatched()) {
            System.out.println(String.format("%d개 일치, 보너스 볼 일치 (%,d원) - %d개", lottoResult.getMatchedAmount(), lottoResult.getReward(), lottoResultEntry.getValue()));
            return;
        }
        System.out.println(String.format("%d개 일치 (%,d원) - %d개", lottoResult.getMatchedAmount(), lottoResult.getReward(), lottoResultEntry.getValue()));
    }

    public static void printTotalLottoResult(Map<LottoResult, Integer> totalLottoResult) {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Map.Entry<LottoResult, Integer> lottoResult: totalLottoResult.entrySet()) {
            printLottoResult(lottoResult);
        }
    }

    public static void printRevenueRate(double revenueRate) {
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", revenueRate));
    }

    public static void printErrorMessage(String message) {
        System.out.println(String.format("[ERROR] %s", message));
    }

}
