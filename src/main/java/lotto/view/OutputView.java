package lotto.view;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import lotto.domain.Rank;

public class OutputView {
    private static final String LOTTO_RESULT_FORMAT = """
            3개 일치 (%s원) - %d개
            4개 일치 (%s원) - %d개
            5개 일치 (%s원) - %d개
            5개 일치, 보너스 볼 일치 (%s원) - %d개
            6개 일치 (%s원) - %d개
            """;

    public void printPurchaseAmountRequest() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printPurchasedLottos(List<List<Integer>> lottos) {
        System.out.println();
        System.out.printf("%d개를 구매했습니다.%n", lottos.size());

        lottos.forEach(this::printPurchasedLotto);
    }

    private void printPurchasedLotto(List<Integer> lotto) {
        String[] lottoNumbers = lotto.stream()
                .sorted()
                .map(String::valueOf)
                .toArray(String[]::new);

        String joinedLottoNumbers = String.join(", ", lottoNumbers);

        System.out.printf("[%s]%n", joinedLottoNumbers);
    }

    public void printWinningNumbersRequest() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void printBonusNumberRequest() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printResult(Map<Rank, Integer> result) {
        System.out.println();
        System.out.println("당첨 통계\n" + "---");
        System.out.printf(LOTTO_RESULT_FORMAT,
                formatting(Rank.FIFTH.getPrize()), result.getOrDefault(Rank.FIFTH, 0),
                formatting(Rank.FOURTH.getPrize()), result.getOrDefault(Rank.FOURTH, 0),
                formatting(Rank.THIRD.getPrize()), result.getOrDefault(Rank.THIRD, 0),
                formatting(Rank.SECOND.getPrize()), result.getOrDefault(Rank.SECOND, 0),
                formatting(Rank.FIRST.getPrize()), result.getOrDefault(Rank.FIRST, 0));
    }

    private String formatting(long number) {
        DecimalFormat formatter = new DecimalFormat("#,###");
        return formatter.format(number);
    }

    public void printProfitRate(long prize, long purchaseAmount) {
        double rate = Math.round((double) (prize * 1000) / purchaseAmount) / 10.0;
        System.out.println("총 수익률은 " + rate + "%입니다.");
    }

    public void printExceptionMessage(IllegalArgumentException e) {
        System.out.println("[ERROR] " + e.getMessage());
    }
}
