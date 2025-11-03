package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("당첨 번호(Lotto)와 보너스 번호로 WinningLotto 객체를 생성한다.")
    @Test
    void createWinningLotto() {
        // given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        // when
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        // then
        assertThat(winningLotto).isNotNull();
    }

    @DisplayName("보너스 번호가 당첨 번호(Lotto)와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        // given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 6; // (중복)

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("Lotto가 WinningLotto와 비교하여 1등(Rank.FIRST)을 반환한다.")
    @Test
    void Lotto가_WinningLotto와_비교하여_1등을_반환한다() {
        // given
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7); // 6개 일치, 보너스 X

        // when
        Rank rank = myLotto.compare(winningLotto);

        // then
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("Lotto가 WinningLotto와 비교하여 2등(Rank.SECOND)을 반환한다.")
    @Test
    void Lotto가_WinningLotto와_비교하여_2등을_반환한다() {
        // given
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 내 로또에 보너스 번호 7 포함
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7); // 5개 일치, 보너스 O

        // when
        Rank rank = myLotto.compare(winningLotto);

        // then
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("Lotto가 WinningLotto와 비교하여 3등(Rank.THIRD)을 반환한다.")
    @Test
    void Lotto가_WinningLotto와_비교하여_3등을_반환한다() {
        // given
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8)); // 5개 일치, 보너스 X
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);

        // when
        Rank rank = myLotto.compare(winningLotto);

        // then
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("Lotto가 WinningLotto와 비교하여 5등(Rank.FIFTH)을 반환한다.")
    @Test
    void Lotto가_WinningLotto와_비교하여_5등을_반환한다() {
        // given
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 8, 9, 10)); // 3개 일치
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);

        // when
        Rank rank = myLotto.compare(winningLotto);

        // then
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("Lotto가 WinningLotto와 비교하여 낙첨(Rank.MISS)을 반환한다.")
    @Test
    void Lotto가_WinningLotto와_비교하여_낙첨을_반환한다() {
        // given
        Lotto myLotto = new Lotto(List.of(1, 2, 8, 9, 10, 11)); // 2개 일치
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);

        // when
        Rank rank = myLotto.compare(winningLotto);

        // then
        assertThat(rank).isEqualTo(Rank.MISS);
    }
}