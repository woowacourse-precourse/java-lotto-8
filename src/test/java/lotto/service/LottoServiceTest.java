package lotto.service;

import lotto.domain.*;
import lotto.domain.generator.FixedLottoGenerator;
import lotto.domain.generator.LottoGenerator;
import lotto.domain.generator.RandomLottoGenerator;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {
    private static WinningNumbers createWinningNumbers(List<Integer> numbers, int bonus) {
        return new WinningNumbers(new LottoNumbers(numbers), new BonusNumber(bonus));
    }

    @Test
    void 발행한_개수만큼_로또를_생성한다() {
        LottoGenerator generator = new RandomLottoGenerator();
        LottoService service = new LottoService(generator);

        List<Lotto> lottos = service.generateLottos(3);

        assertThat(lottos.size()).isEqualTo(3);
    }

    @Test
    void 추첨_결과를_계산한다() {
        FixedLottoGenerator generator = new FixedLottoGenerator();
        Money money = new Money(5000);
        WinningNumbers winningNumbers = createWinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoService service = new LottoService(generator);
        List<Lotto> lottos = generator.generateLottos(
                List.of(1, 2, 3, 4, 7, 8),
                List.of(12, 18, 20, 25, 32, 41),
                List.of(33, 34, 35, 36, 37, 38),
                List.of(1, 3, 8, 25, 30, 40),
                List.of(9, 15, 24, 34, 38, 43)
        );

        LottoResult result = service.draw(lottos, winningNumbers, money);

        assertThat(Arrays.stream(Rank.values())
                .map(result::countOf)
                .toList()
        ).containsExactly(0, 0, 0, 1, 0, 4);
        assertThat(result.calculateProfitRate()).isEqualTo(1000.0);
    }
}