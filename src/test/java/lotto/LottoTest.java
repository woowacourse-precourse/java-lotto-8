package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성

    @Test
    void 로또_번호가_1에서_45_사이가_아니면_예외가_발생한다() {
        // 0 포함 → 유효하지 않음
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("1~45 사이");

        // 46 포함 → 유효하지 않음
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("1~45 사이");
    }
    @Test
    void 로또_6개_모두_일치하면_1등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoRank rank = lotto.checkNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        assertThat(rank).isEqualTo(LottoRank.FIRST);
    }

    @Test
    void 로또_5개_보너스_일치하면_2등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoRank rank = lotto.checkNumber(List.of(1, 2, 3, 4, 5, 7), 6);
        assertThat(rank).isEqualTo(LottoRank.SECOND);
    }

    @Test
    void 로또_5개만_일치하면_3등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoRank rank = lotto.checkNumber(List.of(1, 2, 3, 4, 5, 9), 10);
        assertThat(rank).isEqualTo(LottoRank.THIRD);
    }

    @Test
    void 로또_4개_일치하면_4등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoRank rank = lotto.checkNumber(List.of(1, 2, 3, 4, 9, 10), 11);
        assertThat(rank).isEqualTo(LottoRank.FOURTH);
    }

    @Test
    void 로또_3개_일치하면_5등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoRank rank = lotto.checkNumber(List.of(1, 2, 3, 9, 10, 11), 12);
        assertThat(rank).isEqualTo(LottoRank.FIFTH);
    }

    @Test
    void 로또_2개_이하_일치하면_꽝이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoRank rank = lotto.checkNumber(List.of(1, 2, 9, 10, 11, 12), 13);
        assertThat(rank).isEqualTo(LottoRank.NONE);
    }
}
