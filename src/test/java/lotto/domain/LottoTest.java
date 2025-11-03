package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 로또_번호의_개수가_6개보다_적으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 로또_번호가_범위를_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");

        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 유효한_로또_번호는_정상적으로_생성되고_정렬된다() {
        Lotto lotto = new Lotto(List.of(6, 1, 3, 2, 5, 4));

        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("보너스 번호 포함 여부를 확인한다.")
    @Test
    void 보너스_번호_포함_여부를_확인한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.containsNumber(1)).isTrue();
        assertThat(lotto.containsNumber(7)).isFalse();
    }

    @Test
    void 로또_번호와_당첨번호를_비교하여_일치_개수를_계산한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.countMatchingNumbers(List.of(1, 2, 7, 8, 9, 10))).isEqualTo(2);
        assertThat(lotto.countMatchingNumbers(List.of(1, 2, 3, 4, 5, 6))).isEqualTo(6);
    }

    @Test
    void 요청한_개수만큼_로또를_생성한다() {
        List<Lotto> lottos = Lotto.generateLottos(5);

        assertThat(lottos).hasSize(5);
    }

    @Test
    void 생성된_로또는_모두_유효한_형태이다() {
        List<Lotto> lottos = Lotto.generateLottos(3);

        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers()).hasSize(6);
            for (Integer number : lotto.getNumbers()) {
                assertThat(number).isBetween(1, 45);
            }
        }
    }

    @Test
    void 생성된_로또는_중복되지_않는다() {
        List<Lotto> lottos = Lotto.generateLottos(10);

        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers().stream().distinct().count()).isEqualTo(6);
        }
    }
}
