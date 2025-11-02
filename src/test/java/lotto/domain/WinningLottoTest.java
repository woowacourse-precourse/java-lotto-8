package lotto.domain;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {

    @DisplayName("보너스 번호가 1~45가 아닌 걍우 예외를 발생시킨다.")
    @Test
    void validate_bonusNumberInBoundary() {
        Lotto testLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 46;

        Assertions.assertThatThrownBy(() -> new WinningLotto(testLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 로또 번호와 중복될 경우 예외를 발생시킨다.")
    @Test
    void validate_bonusNumberDuplicates() {
        Lotto testLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 6;

        Assertions.assertThatThrownBy(() -> new WinningLotto(testLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("번호 6개가 일치하면 1등에 당첨된다.")
    @Test
    void win_first() {
        Assertions.assertThat(Rank.valueOf(6, false)).isEqualTo(Rank.FIRST);
    }

    @DisplayName("번호 5개와 보너스 번호가 일치하면 2등에 당첨된다.")
    @Test
    void win_second() {
        Assertions.assertThat(Rank.valueOf(5, true)).isEqualTo(Rank.SECOND);
    }

    @DisplayName("번호 5개만 일치하면 3등에 당첨된다.")
    @Test
    void win_third() {
        Assertions.assertThat(Rank.valueOf(5, false)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("번호 4개가 일치하면 4등에 당첨된다.")
    @Test
    void win_fourth() {
        Assertions.assertThat(Rank.valueOf(4, false)).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("번호 3개가 일치하면 5등에 당첨된다.")
    @Test
    void win_fifth() {
        Assertions.assertThat(Rank.valueOf(3, false)).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("번호 2개가 일치하면 꽝(MISS)이다.")
    @Test
    void win_miss_2_matches() {
        Assertions.assertThat(Rank.valueOf(2, false)).isEqualTo(Rank.MISS);
    }
}
