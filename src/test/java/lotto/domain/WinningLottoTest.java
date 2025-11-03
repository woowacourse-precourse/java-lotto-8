package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class WinningLottoTest {

    private WinningLotto winningLotto;

    @BeforeEach
    void setUp() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        winningLotto = new WinningLotto(new Lotto(winningNumbers), bonusNumber);
    }

    @Test
    void 일등_당첨() {
        // when
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // then
        Assertions.assertThat(winningLotto.match(lotto)).isEqualTo(Rank.FIRST);
    }

    @Test
    void 이등_당첨() {
        // when
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        // then
        Assertions.assertThat(winningLotto.match(lotto)).isEqualTo(Rank.SECOND);
    }

    @Test
    void 꽝() {
        // when
        Lotto lotto = new Lotto(List.of(1, 8, 9, 10, 11, 12));

        // then
        Assertions.assertThat(winningLotto.match(lotto)).isEqualTo(Rank.MISS);
    }
}