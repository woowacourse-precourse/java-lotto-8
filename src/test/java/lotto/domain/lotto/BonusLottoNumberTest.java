package lotto.domain.lotto;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class BonusLottoNumberTest {

    @DisplayName("보너스 번호가 범위에 맞지 않다면 예외가 발생한다.")
    @Test
    void 보너스_번호가_범위에_맞지_않다면_예외가_발생한다() {
        assertThatThrownBy(() -> {
            new LottoBonusNumber(50);
            new LottoBonusNumber(-1);
        })
                .isInstanceOf(IllegalArgumentException.class);
    }

}