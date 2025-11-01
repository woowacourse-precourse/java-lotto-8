package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BonusNumberTest {
    @Test
    void 보너스_번호로_유효하지_않은_범위의_숫자_입력_경계값_테스트1() {
        assertThatThrownBy(() -> new BonusNumber(46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호로_유효하지_않은_범위의_숫자_입력_경계값_테스트2() {
        assertThatThrownBy(() -> new BonusNumber(0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
