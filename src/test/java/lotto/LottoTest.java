package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 생성 시 내부 숫자는 정렬되어 저장됨")
    void 로또_번호는_정렬되어_저장됨() {
        Lotto lotto = new Lotto(List.of(1, 4, 3, 5, 2, 6));
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("1등 판단")
    void match_six() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto win = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Rank r = lotto.matchOther(win, 7);
        assertThat(r).isEqualTo(Rank.SIX);
    }

    @Test
    @DisplayName("2등 판단")
    void match_five_bonus() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto win = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Rank r = lotto.matchOther(win, 7);
        assertThat(r).isEqualTo(Rank.FIVE_BONUS);
    }

    @Test
    @DisplayName("3등 판단")
    void match_five() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        Lotto win = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Rank r = lotto.matchOther(win, 7);
        assertThat(r).isEqualTo(Rank.FIVE);
    }

    @Test
    @DisplayName("4등 판단")
    void match_four() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 8, 9));
        Lotto win = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Rank r = lotto.matchOther(win, 7);
        assertThat(r).isEqualTo(Rank.FOUR);
    }

    @Test
    @DisplayName("5등 판단")
    void match_three() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
        Lotto win = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Rank r = lotto.matchOther(win, 7);
        assertThat(r).isEqualTo(Rank.THREE);
    }

    @Test
    @DisplayName("탈락")
    void match_others() {
        Lotto lotto = new Lotto(List.of(1, 2, 8, 9, 10, 11));
        Lotto win = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Rank r = lotto.matchOther(win, 7);
        assertThat(r).isEqualTo(Rank.OTHERS);
    }
}
