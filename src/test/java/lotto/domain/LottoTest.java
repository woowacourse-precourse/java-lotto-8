package lotto.domain;

import lotto.dto.LottoMatchInfo;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class LottoTest {
    @Test
    void 로또_번호가_6개를_초과하면_예외_발생() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외_발생() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호_비교_테스트(){
        Lotto myLotto = new Lotto(List.of(1,2,3,4,5,6));
        Lotto winningLotto = new Lotto(List.of(6,7,8,9,10,11));
        int bonusNumber = 99;

        assertThat(myLotto.countMatchedNumber(winningLotto, bonusNumber))
                .isEqualTo(new LottoMatchInfo(1, false));
    }

    @Test
    void 로또_번호_비교_보너스_포함_테스트(){
        Lotto myLotto = new Lotto(List.of(1,2,3,4,5,6));
        Lotto winningLotto = new Lotto(List.of(6,7,8,9,10,11));
        int bonusNumber = 5;

        assertThat(myLotto.countMatchedNumber(winningLotto, bonusNumber))
                .isEqualTo(new LottoMatchInfo(1, true));
    }
}
