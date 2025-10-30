package lotto.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.common.exception.ErrorMessage;
import lotto.common.snapshot.Statistics;
import lotto.model.Lotto;
import lotto.model.Money;
import lotto.model.PurchasedLottos;
import lotto.model.Rank;
import lotto.model.WinLotto;
import lotto.util.LottoGenerator;

public class LottoService {

    public PurchasedLottos createLottos(final Money money) {
        long count = money.tickets();
        List<Lotto> lottos = LottoGenerator.generate(count);

        return new PurchasedLottos(lottos);
    }

    public int matchCount(final Lotto purchased, final WinLotto win) {
        return (int) purchased.numbers().stream()
                .filter(win.winLotto().numbers()::contains)
                .count();
    }

    public Rank evaluateRank(final Lotto purchased, final WinLotto win) {
        int matches = matchCount(purchased, win);
        boolean bonusMatched = purchased.numbers().contains(win.bonusNumber());
        return Rank.of(matches, bonusMatched);
    }

    public Map<Rank, Long> aggregateRanks(final PurchasedLottos purchased, final WinLotto win) {
        EnumMap<Rank, Long> result = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) {
            result.put(r, 0L);
        }

        purchased.asList().stream()
                .map(l -> evaluateRank(l, win))
                .forEach(r -> result.put(r, result.get(r) + 1));

        return result;
    }

    public BigDecimal calculateYield(final Map<Rank, Long> counts, final Money money) {
        long denominator = money.value();
        if (denominator == 0) {
            throw new IllegalArgumentException(ErrorMessage.DIVIDE_BY_ZERO_IN_PROFIT_CALCULATION.message());
        }

        long totalPrize =
                counts.entrySet().stream()
                        .mapToLong(e -> e.getKey().prize() * e.getValue())
                        .sum();

        return BigDecimal.valueOf(totalPrize)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(denominator), 1, RoundingMode.HALF_UP);
    }

    public Statistics summarize(final PurchasedLottos purchased, final WinLotto win, final Money money) {
        Map<Rank, Long> counts = aggregateRanks(purchased, win);
        BigDecimal yield = calculateYield(counts, money);
        return new Statistics(counts, yield);
    }
}
