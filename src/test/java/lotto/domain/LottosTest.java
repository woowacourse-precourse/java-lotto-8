package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottosTest {
    @Test
    @DisplayName("Lottos 생성 및 추가 테스트")
    void createLottos() {
        Lottos lottos = Lottos.of(new ArrayList<>());
        Lotto lotto = Lotto.of(List.of(1, 2, 3, 4, 5, 6));
        lottos.add(lotto);

        assertThat(lottos).isEqualTo(lottos);
    }
}
