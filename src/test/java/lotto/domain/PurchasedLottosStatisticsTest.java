package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.domain.aggregate.PurchasedLottos;
import lotto.domain.entity.Lotto;
import lotto.domain.rule.LottoRank;
import lotto.domain.vo.WinningLotto;
import lotto.port.NumberGenerator;
import org.junit.jupiter.api.Test;

class PurchasedLottosStatisticsTest {

    @Test
    void 여러_로또의_등수를_집계한다() {
        NumberGenerator stub = createGeneratorWithVariousTickets();

        PurchasedLottos purchased = createPurchasedLottos(3, stub);

        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Map<LottoRank, Integer> counts = purchased.countRanks(winning);
        Map<LottoRank, Integer> expected = Map.of(
                LottoRank.FIRST, 1,
                LottoRank.SECOND, 1,
                LottoRank.THIRD, 0,
                LottoRank.FOURTH, 0,
                LottoRank.FIFTH, 1,
                LottoRank.MISS, 0
        );

        assertThat(counts).isEqualTo(expected);
    }

    private NumberGenerator createGeneratorWithVariousTickets() {
        var tickets = List.of(
                List.of(1, 2, 3, 4, 5, 6),
                List.of(1, 2, 3, 4, 5, 7),
                List.of(1, 2, 3, 9, 10, 11)
        );
        AtomicInteger idx = new AtomicInteger();
        return () -> tickets.get(idx.getAndIncrement());
    }

    private PurchasedLottos createPurchasedLottos(int count, NumberGenerator generator) {
        List<Lotto> created = IntStream.range(0, count)
                .mapToObj(i -> new Lotto(generator.generate()))
                .collect(Collectors.toList());
        return new PurchasedLottos(created);
    }
}
