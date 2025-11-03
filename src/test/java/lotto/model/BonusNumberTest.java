package lotto.model;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class BonusNumberTest {

    private static final WinningLotto WINNING_LOTTO = new WinningLotto(List.of(1, 2, 3, 4, 5, 6));

    @Test
    void 보너스_번호는_1부터_45_사이여야_한다() {
        assertThatThrownBy(() -> new BonusNumber(0, WINNING_LOTTO))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 보너스_번호는_당첨_번호와_중복될_수_없다() {
        assertThatThrownBy(() -> new BonusNumber(1, WINNING_LOTTO))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 정상적인_보너스_번호는_생성에_성공한다() {
        assertThatCode(() -> new BonusNumber(45, WINNING_LOTTO))
                .doesNotThrowAnyException();
    }
}
