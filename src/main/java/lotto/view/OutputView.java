package lotto.view;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoTickets;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public class OutputView {
    private static final String MESSAGE_TICKET_COUNT = "%d개를 구매했습니다.";
    private static final String HEADER_RESULTS = "당첨 통계";
    private static final String SEPARATOR_RESULTS = "---";
    private static final String FORMAT_RESULTS = "%s (%,d원) - %d개";
    private static final String FORMAT_PROFIT_RATE = "총 수익률은 %,.1f%%입니다.";

    private static final List<Rank> PRINT_RANKS = List.of(
            Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST
    );

    public void printLottoTickets(LottoTickets tickets) {
        System.out.printf(MESSAGE_TICKET_COUNT + "%n", tickets.size());

        for (Lotto lotto : tickets.getTickets()) {
            String formattedLotto = formatLottoNumbers(lotto);
            System.out.println(formattedLotto);
        }
    }

    private String formatLottoNumbers(Lotto lotto) {
        return lotto.getNumbers().stream()
                .map(LottoNumber::number)
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));
    }

    public void printWinningResults(LottoResult result) {
        System.out.println(HEADER_RESULTS);
        System.out.println(SEPARATOR_RESULTS);

        Map<Rank, Long> winningResults = result.getWinningResults();

        for (Rank rank : PRINT_RANKS) {
            System.out.printf(FORMAT_RESULTS + "%n",
                    rank.getDescription(),
                    rank.getPrizeMoney(),
                    winningResults.get(rank));
        }
    }

    public void printProfitRate(double profitRate) {
        System.out.printf(FORMAT_PROFIT_RATE + "%n", profitRate);
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
