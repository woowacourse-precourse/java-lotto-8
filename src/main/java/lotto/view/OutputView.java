package lotto.view;

import lotto.domain.LottoRank;
import lotto.Lotto;

import java.util.List;
import java.util.Map;

public class OutputView {
    private static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String PURCHASED_MESSAGE = "%d개를 구매했습니다.";
    private static final String INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";
    private static final String WINNING_STATISTICS = "당첨 통계";
    private static final String DIVIDER = "---";
    private static final String RANK_RESULT = "%s - %d개";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";
    private static final String ERROR_PREFIX = "[ERROR] ";

    public void printInputPurchaseAmount() {
        System.out.println(INPUT_PURCHASE_AMOUNT);
    }

    public void printLottos(List<Lotto> purchasedLottos) {
        System.out.println();
        System.out.println(String.format(PURCHASED_MESSAGE, purchasedLottos.size()));
        purchasedLottos.forEach(lotto -> System.out.println(lotto.toString()));
        System.out.println();
    }

    public void printInputWinningNumbers() {
        System.out.println(INPUT_WINNING_NUMBERS);
    }

    public void printInputBonusNumber() {
        System.out.println(INPUT_BONUS_NUMBER);
    }

    public void printStatistics(Map<LottoRank, Integer> result) {
        System.out.println();
        System.out.println(WINNING_STATISTICS);
        System.out.println(DIVIDER);

        // 5등부터 1등 순서대로 출력 (요구 사항 순서)
        printRankResult(LottoRank.FIFTH, result.getOrDefault(LottoRank.FIFTH, 0));
        printRankResult(LottoRank.FOURTH, result.getOrDefault(LottoRank.FOURTH, 0));
        printRankResult(LottoRank.THIRD, result.getOrDefault(LottoRank.THIRD, 0));
        printRankResult(LottoRank.SECOND, result.getOrDefault(LottoRank.SECOND, 0));
        printRankResult(LottoRank.FIRST, result.getOrDefault(LottoRank.FIRST, 0));
    }

    // indent depth 1 유지
    private void printRankResult(LottoRank rank, int count) {
        if (!rank.isMiss()) {
            System.out.println(String.format(RANK_RESULT, rank.getMessage(), count));
        }
    }

    // 수익률 출력은 소수점 둘째 자리에서 반올림(첫째 자리까지 출력)
    public void printProfitRate(double profitRate) {
        System.out.println(String.format(PROFIT_RATE_MESSAGE, profitRate));
    }

    public void printError(String message) {
        System.out.println(ERROR_PREFIX + message);
    }
}