package lotto.domain;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoBonusNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoWiningNumbersTest {

    @DisplayName("보너스 번호가 최초 입력 6자리 번호와 겹치면 예외 발생")
    @Test
    void 보너스_번호가_최초_입력_6자리_번호와_겹치면_예외_발생() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoBonusNumber bonusNumber = new LottoBonusNumber(6);

        assertThatThrownBy(() -> new LottoWiningNumbers(lotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

}