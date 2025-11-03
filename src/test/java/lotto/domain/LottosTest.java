package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottosTest {

    @Test
    @DisplayName("로또를 추첨하여 당첨 결과를 정상 반환")
    void 로또를_추첨하여_당첨_결과를_정상_반환() {
        Lotto base = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = WinningNumbers.of(base, 7);

        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(1, 2, 3, 4, 5, 31)),
                new Lotto(List.of(1, 2, 31, 32, 33, 34))
        ));

        DrawResult result = lottos.drawBy(winningNumbers);

        assertThat(result.countOf(WinningRules.FIRST)).isEqualTo(1);
        assertThat(result.countOf(WinningRules.SECOND)).isEqualTo(1);
        assertThat(result.countOf(WinningRules.THIRD)).isEqualTo(1);
        assertThat(result.countOf(WinningRules.FOURTH)).isZero();
        assertThat(result.countOf(WinningRules.FIFTH)).isZero();
        assertThat(result.countOf(WinningRules.NO_WIN)).isEqualTo(1);
    }
}
