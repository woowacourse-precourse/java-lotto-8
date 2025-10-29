package lotto;

import camp.nextstep.edu.missionutils.test.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
    @DisplayName("로또 번호의 범위를 벗어날 경우 예외가 발생한다.")
    @Test
    void 로또_번호의_범위를_벗어날경우_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호와 당첨 번호가 일치할 때 맞은 갯수를 반환한다")
    @Test
    void 로또_번호와_당첨_번호가_일치할때_맞은_갯수를_반환한다() {
        Assertions.assertSimpleTest(() -> {
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            List<Integer> winningNumbers = List.of(1, 2, 3, 14, 25, 36);

            int expected = 3;
            int actual = lotto.getMatch(winningNumbers);
            assertEquals(expected, actual);
        });
    }

    @DisplayName("로또 번호가 보너스 번호를 포함하고 있을 때 참을 반환한다")
    @Test
    void 로또_번호가_보너스_번호를_포함하고_있을때_참을_반환한다() {
        Assertions.assertSimpleTest(() -> {
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            int bonus = 5;

            boolean expected = true;
            boolean actual = lotto.hasNumber(bonus);
            assertEquals(expected, actual);
        });

    }
}
