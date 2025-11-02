package lotto.view;

import java.util.List;
import lotto.model.Lotto;
import lotto.model.LottoPrize;

public class OutputView {
    private static final String LOTTOS_COUNT_MESSAGE = "개를 구매했습니다.";
    private static final String BONUS_BALL_MATCH_MESSAGE = ", 보너스 볼 일치";
    private static final String LOTTO_RESULT_HEADER = "당첨 통계";
    private static final String RETURN_RATE_PREFIX = "총 수익률은 ";
    private static final String RETURN_RATE_SUFFIX = "%%입니다.";
    private static final String DIVIDER = "---";

    public void printLottoNumbers(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + LOTTOS_COUNT_MESSAGE);
        lottos.stream()
                .map(Lotto::toString)
                .forEach(System.out::println);
    }

    public void printResultHeader() {
        System.out.println();
        System.out.println(LOTTO_RESULT_HEADER);
        System.out.println(DIVIDER);
    }

    public void printLottoResult(LottoPrize prize, int count) {
        StringBuilder stringBuilder = new StringBuilder();
        if (prize == LottoPrize.SECOND) {
            stringBuilder.append(BONUS_BALL_MATCH_MESSAGE);
        }

        String result = String.format("%d개 일치%s (%,d원) - %d개", prize.getMatchCount(), stringBuilder,
                prize.getPrizeMoney(), count);
        System.out.println(result);
    }

    public void printReturnRate(double returnRate) {
        System.out.printf(RETURN_RATE_PREFIX + "%.1f" + RETURN_RATE_SUFFIX, returnRate);
    }

    public void printErrorMessage(IllegalArgumentException e) {
        System.out.println();
        System.out.println(e.getMessage());
    }
}
