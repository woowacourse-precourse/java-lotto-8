package lotto.domain;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {

    private WinningLotto winningLotto;

    @BeforeEach
    void setUp() {
        Lotto mainLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        this.winningLotto = new WinningLotto(mainLotto, 7);
    }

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

    @DisplayName("사용자 로또 번호가 6개 일치하면 1등 Rank를 반환한다.")
    @Test
    void match_first_place() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Rank result = winningLotto.match(userLotto);

        Assertions.assertThat(result).isEqualTo(Rank.FIRST);
    }

    @DisplayName("사용자 로또 번호 5개와 보너스 번호가 일치하면 2등 Rank를 반환한다.")
    @Test
    void match_second_place() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Rank result = winningLotto.match(userLotto);

        Assertions.assertThat(result).isEqualTo(Rank.SECOND);
    }

    @DisplayName("사용자 로또 번호가 5개 일치하면 3등 Rank를 반환한다. (보너스 번호 x)")
    @Test
    void match_third_place() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 8, 6));
        Rank result = winningLotto.match(userLotto);

        Assertions.assertThat(result).isEqualTo(Rank.THIRD);
    }

    @DisplayName("사용자 로또 번호가 4개 일치하면 4등 Rank를 반환한다.")
    @Test
    void match_fourth_place() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 8, 9));
        Rank result = winningLotto.match(userLotto);

        Assertions.assertThat(result).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("사용자 로또 번호가 3개 일치하면 5등 Rank를 반환한다.")
    @Test
    void match_fifth_place() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
        Rank result = winningLotto.match(userLotto);

        Assertions.assertThat(result).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("사용자 로또 번호가 2개 이하 일치하면 MISS Rank를 반환한다.")
    @Test
    void match_miss_place() {
        Lotto userLotto = new Lotto(List.of(1, 2, 13, 14, 15, 16));
        Rank result = winningLotto.match(userLotto);

        Assertions.assertThat(result).isEqualTo(Rank.MISS);
    }
}
