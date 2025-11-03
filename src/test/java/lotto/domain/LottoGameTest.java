package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoGameTest {
    @Test
    @DisplayName("로또 결과가 4등 - 1장, 5등 - 2장 집계")
    void match() {
        LottoGame lottoGame = new LottoGame(Money.from(5_000), money -> createTestLottos());

        WinningLotto winningLotto =
                WinningLotto.of(Lotto.of(Arrays.asList(1, 2, 3, 4, 5, 6)), 7);

        LottoResult result = lottoGame.match(winningLotto);

        assertThat(result.getCount(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.getCount(Rank.FIFTH)).isEqualTo(2);
    }

    private Lottos createTestLottos() {
        return Lottos.of(new ArrayList<>(List.of(
                lotto(1, 2, 3, 4, 11, 12),
                lotto(1, 2, 3, 10, 11, 12),
                lotto(1, 2, 3, 10, 11, 13),
                lotto(1, 2, 9, 10, 11, 13),
                lotto(1, 2, 19, 20, 21, 22)
        )));
    }

    private Lotto lotto(Integer... numbers) {
        return Lotto.of(Arrays.asList(numbers));
    }
}