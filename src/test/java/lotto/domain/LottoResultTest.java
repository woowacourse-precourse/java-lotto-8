package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {
    @Test
    void 등수별_당첨_내역을_집계한다() {
        List<Lotto> lottos = new ArrayList<>();
        Money money = new Money(4000);
        lottos.add(Lotto.from(List.of(1, 2, 3, 4, 5, 6)));
        lottos.add(Lotto.from(List.of(1, 2, 3, 4, 5, 7)));
        lottos.add(Lotto.from(List.of(1, 2, 3, 4, 5, 8)));
        lottos.add(Lotto.from(List.of(1, 2, 3, 7, 8, 9)));
        WinningNumbers winningNumbers = new WinningNumbers(new LottoNumbers(List.of(1, 2, 3, 4, 5, 6)), new BonusNumber(7));

        LottoResult result = new LottoResult(lottos, winningNumbers, money);

        assertThat(Arrays.stream(Rank.values())
                        .map(result::countOf)
                        .toList()
        ).containsExactly(1, 1, 1, 0, 1, 0);
    }

    @Test
    void 수익률을_계산한다() {
        List<Lotto> lottos = new ArrayList<>();
        Money money = new Money(5000);
        lottos.add(Lotto.from(List.of(1, 2, 3, 7, 8, 9)));
        lottos.add(Lotto.from(List.of(1, 2, 3, 4, 7, 8)));
        lottos.add(Lotto.from(List.of(10, 11, 12, 13, 14, 15)));
        lottos.add(Lotto.from(List.of(16, 17, 18, 19, 20, 21)));
        lottos.add(Lotto.from(List.of(22, 23, 24, 25, 26, 27)));
        WinningNumbers winningNumbers = new WinningNumbers(new LottoNumbers(List.of(1, 2, 3, 4, 5, 6)), new BonusNumber(7));
        LottoResult result = new LottoResult(lottos, winningNumbers, money);

        assertThat(result.calculateProfitRate()).isEqualTo(1100.0);
    }
}