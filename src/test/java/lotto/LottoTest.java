package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;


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

    @DisplayName("정상적인 6개 번호로 생성 시 예외가 발생하지 않는다")
    @Test
    void 로또_번호가_정상적으로_6개면_예외가_발생하지_않는다() {
        assertDoesNotThrow(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)));
    }

    @DisplayName("로또 번호가 6개 모두 일치하면 4를 반환한다")
    @Test
    void 로또_번호가_6개_모두_일치하면_4를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int result = lotto.result(List.of(1, 2, 3, 4, 5, 6), 7);
        assertThat(result).isEqualTo(4);
    }

    @DisplayName("로또 번호가 5개 일치하고 보너스번호도 일치하면 3을 반환한다")
    @Test
    void 로또_번호가_5개_일치하고_보너스번호도_일치하면_3을_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int result = lotto.result(List.of(1, 2, 3, 4, 5, 7), 7);
        assertThat(result).isEqualTo(3);
    }

    @DisplayName("로또 번호가 5개만 일치하면 2를 반환한다")
    @Test
    void 로또_번호가_5개만_일치하면_2를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int result = lotto.result(List.of(1, 2, 3, 4, 5, 7), 8);
        assertThat(result).isEqualTo(2);
    }

    @DisplayName("로또 번호가 4개 일치하면 1을 반환한다")
    @Test
    void 로또_번호가_4개_일치하면_1을_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int result = lotto.result(List.of(1, 2, 3, 4, 7, 8), 9);
        assertThat(result).isEqualTo(1);
    }

    @DisplayName("로또 번호가 3개 미만이면 음수를 반환한다")
    @Test
    void 로또_번호가_3개_미만이면_음수를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int result = lotto.result(List.of(1, 2, 7, 8, 9, 10), 11);
        assertThat(result).isEqualTo(-1);
    }

    @DisplayName("result 메서드에 잘못된 번호 리스트가 들어오면 예외 발생")
    @Test
    void result_메서드에_잘못된_번호_리스트가_들어오면_예외가_발생한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> lotto.result(List.of(1, 2, 3, 4, 5, 6, 7), 8))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
