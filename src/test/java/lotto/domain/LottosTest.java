package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottosTest {

    @Test
    @DisplayName("로또 여러 장 생성")
    void 로또_여러_장_생성() {
        Lottos lottos = Lottos.createLottos(3000);
        assertThat(lottos.size()).isEqualTo(3);

        for (Lotto lotto : lottos.getLottos()) {
            assertThat(lotto.getNumbers()).hasSize(6)
                    .allMatch(n -> n >= 1 && n <= 45)
                    .doesNotHaveDuplicates();
        }
    }
}
