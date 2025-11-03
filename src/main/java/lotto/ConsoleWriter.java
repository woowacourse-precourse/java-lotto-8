package lotto;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.dto.LottoResult;

import java.util.Arrays;
import java.util.List;

public final class ConsoleWriter {
    private static final String LINE_SEPARATOR = System.lineSeparator(); // 가독성을 위한 줄바꿈
    private static final String ASK_INPUT_MONEY_TEMPLATE = "구입금액을 입력해 주세요.";
    private static final String PURCHASED_AMOUNT_TEMPLATE = LINE_SEPARATOR + "%d개를 구매했습니다.";
    private static final String ASK_WINNING_NUMBER_TEMPLATE = LINE_SEPARATOR + "당첨 번호를 입력해 주세요.";
    private static final String ASK_BONUS_NUMBER_TEMPLATE = LINE_SEPARATOR + "보너스 번호를 입력해 주세요.";
    private static final String LOTTO_RESULT_HEADER_TEMPLATE = LINE_SEPARATOR + "당첨 통계" + LINE_SEPARATOR + "---";
    private static final String LOTTO_RESULT_RANK_TEMPLATE = "%s - %d개";
    private static final String LOTTO_PROFIT_RATE_TEMPLATE = "총 수익률은 %.1f%%입니다.";

    private ConsoleWriter() {}

    public static void askInputMoney() {
        print(ASK_INPUT_MONEY_TEMPLATE);
    }

    public static void printPurchasedLottos(List<Lotto> lottos) {
        print(String.format(PURCHASED_AMOUNT_TEMPLATE, lottos.size()));
        lottos.forEach(lotto -> print(lotto.toString()));
    }

    public static void askWinningNumber() {
        print(ASK_WINNING_NUMBER_TEMPLATE);
    }

    public static void askBonusNumber() {
        print(ASK_BONUS_NUMBER_TEMPLATE);
    }

    public static void printLottoResult(LottoResult lottoResult) {
        print(LOTTO_RESULT_HEADER_TEMPLATE);
        Arrays.stream(Rank.values()).forEach(rank -> {
            int winningCount = lottoResult.earnedRanks().getOrDefault(rank, 0);
            print(String.format(LOTTO_RESULT_RANK_TEMPLATE, rank.getDescription(), winningCount));
        });
        print(String.format(LOTTO_PROFIT_RATE_TEMPLATE, lottoResult.profitRate()));
    }

    public static void printException(Exception e) {
        print(e.getMessage());
    }

    private static void print(String message) {
        System.out.println(message);
    }
}
