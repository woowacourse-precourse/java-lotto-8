package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {
    @DisplayName("보너스 번호 중복 예외 테스트")
    @Test
    void bonusDuplicateTest() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("1등 테스트")
    @Test
    void FirstTest() {
        WinningLotto w = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Rank rank = w.match(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("2,3등 테스트")
    @Test
    void SecondAndThirdTest() {
        WinningLotto w = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        assertThat(w.match(new Lotto(List.of(1, 2, 3, 4, 5, 7)))).isEqualTo(Rank.SECOND);
        assertThat(w.match(new Lotto(List.of(1, 2, 3, 4, 5, 8)))).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4,5등 테스트")
    @Test
    void ForthANDFifthTest() {
        WinningLotto w = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        assertThat(w.match(new Lotto(List.of(1, 2, 3, 4, 9, 10)))).isEqualTo(Rank.FOURTH);
        assertThat(w.match(new Lotto(List.of(1, 2, 3, 9, 10, 11)))).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("꽝 테스트")
    @Test
    void NoneTest() {
        WinningLotto w = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        assertThat(w.match(new Lotto(List.of(1, 2, 9, 10, 11, 12)))).isEqualTo(Rank.NONE);
        assertThat(w.match(new Lotto(List.of(9, 10, 11, 12, 13, 14)))).isEqualTo(Rank.NONE);
    }
}


