package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class LottoGameTest {

    @Test
    void 구입금액은_1000원_단위가_아니면_예외() {
        assertThatThrownBy(() -> new LottoGame(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 구입금액으로_로또_개수를_계산한다() {
        LottoGame game = new LottoGame(8000);
        assertThat(game.count()).isEqualTo(8);
    }
}
