package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinningLottoTest {

    @Test
    @DisplayName("당첨 로또와 일반 로또 매칭 테스트")
    void 당첨로또_매칭() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto lotto3 = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        assertThat(winningLotto.match(lotto1)).isEqualTo(LottoRank.FIRST);
        assertThat(winningLotto.match(lotto2)).isEqualTo(LottoRank.SECOND);
        assertThat(winningLotto.match(lotto3)).isEqualTo(LottoRank.MISS);
    }
}
