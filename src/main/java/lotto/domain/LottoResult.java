package lotto.domain;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.constants.Rank;

public class LottoResult {

    private static final String PROFIT_MESSAGE_FORMAT = "총 수익률은 %,.1f%%입니다.";
    private static final String RESULT_MESSAGE_FORMAT = "%d개 일치 (%,d원) - %d개";
    private static final String BONUS_RESULT_MESSAGE_FORMAT = "%d개 일치, 보너스 볼 일치 (%,d원) - %d개";

    private final LottoMachine lottoMachine;
    private final WinningLotto winningLotto;

    public LottoResult(final LottoMachine lottoMachine, final WinningLotto winningLotto) {
        this.lottoMachine = lottoMachine;
        this.winningLotto = winningLotto;
    }

    public void printStatics() {
        final Map<Rank, Long> resultStatics = getResult();

        for (final Rank rank : Rank.values()) {
            if (rank == Rank.MISS) {
                continue;
            }

            final String resultMessage = generateResultMessage(rank, resultStatics);
            System.out.println(resultMessage);
        }
        printProfit();
    }

    private void printProfit() {
        final String profitMessage = String.format(PROFIT_MESSAGE_FORMAT, getProfit());

        System.out.println(profitMessage);
    }

    private String generateResultMessage(final Rank rank, final Map<Rank, Long> resultStatics) {
        if (rank == Rank.SECOND) {
            return String.format(BONUS_RESULT_MESSAGE_FORMAT,
                    rank.getMatchCount(), rank.getPrize(), resultStatics.getOrDefault(rank, 0L)
            );
        }

        return String.format(RESULT_MESSAGE_FORMAT,
                rank.getMatchCount(), rank.getPrize(), resultStatics.getOrDefault(rank, 0L)
        );
    }

    private List<Lotto> getLottos() {
        return lottoMachine.getLottos();
    }

    private Map<Rank, Long> getResult() {
        return getLottos().stream()
                .map(it -> Rank.of(winningLotto.matchLottoCount(it), winningLotto.hasBonusNumber(it)))
                .collect(Collectors.groupingBy(it -> it, Collectors.counting()));
    }

    private Long getTotalPrize() {
        return getResult().entrySet().stream()
                .mapToLong(it -> it.getKey().getPrize() * it.getValue())
                .sum();
    }

    private Double getProfit() {
        final double totalPrize = getTotalPrize();
        final Integer money = lottoMachine.getMoney();

        return totalPrize / money * 100.0;
    }

    public LottoMachine getLottoMachine() {
        return lottoMachine;
    }

    public WinningLotto getWinningLotto() {
        return winningLotto;
    }
}
