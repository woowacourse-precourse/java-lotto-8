package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottosTest {

    @DisplayName("구입 금액이 1,000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lottos(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액에 맞는 로또 개수를 생성한다.")
    @Test
    void 구입_금액에_맞는_로또_개수를_생성한다() {
        Lottos lottos = new Lottos(5000);

        assertThat(lottos.getCount()).isEqualTo(5);
    }

    @DisplayName("생성된 모든 로또를 반환한다.")
    @Test
    void 생성된_모든_로또를_반환한다() {
        Lottos lottos = new Lottos(3000);

        assertThat(lottos.getLottos()).hasSize(3);
    }

    @DisplayName("생성된 각 로또는 6개의 번호를 가진다.")
    @Test
    void 생성된_각_로또는_6개의_번호를_가진다() {
        Lottos lottos = new Lottos(2000);

        for (Lotto lotto : lottos.getLottos()) {
            assertThat(lotto.getNumbers()).hasSize(6);
        }
    }
}