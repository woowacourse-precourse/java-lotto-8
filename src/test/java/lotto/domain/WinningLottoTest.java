package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {
    @Test
    void 보너스_번호가_당첨번호랑_겹치면_예외_발생() {
        assertThatThrownBy(() -> WinningLotto.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)), new BonusNumber(1)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
