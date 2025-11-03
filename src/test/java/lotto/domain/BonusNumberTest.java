package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class BonusNumberTest {
    @Test
    void 보너스_번호에_당첨_번호와_중복된_숫자가_있으면_예외가_발생한다() {
        WinningLotto winningLotto = new WinningLotto(List.of(1,2,3,4,5,6));
        assertThatThrownBy(() -> new BonusNumber(6, winningLotto))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호에_허용된_숫자를_벗어난_숫자가_있다면_예외가_발생한다() {
        WinningLotto winningLotto = new WinningLotto(List.of(1,2,3,4,5,6));
        Assertions.assertThatThrownBy(() -> new BonusNumber(46, winningLotto))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
