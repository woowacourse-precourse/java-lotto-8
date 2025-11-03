package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @DisplayName("겹치는 숫자를 구할 수 있다.")
    @Test
    void getSameOrdinaryNumberCount() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 9, 4, 5));

        assertEquals(5, lotto1.getSameOrdinaryLottoNumberCount(lotto2.getNumbers()));
    }

    @DisplayName("겹치는 보너스 숫자를 구할 수 있다.")
    @Test
    void getSameBonusNumberCount() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 9, 4, 5));
        lotto1.addLottoNumber(new LottoNumber(LottoNumberType.BONUS_NUMBER, 10));
        lotto2.addLottoNumber(new LottoNumber(LottoNumberType.BONUS_NUMBER, 10));

        assertEquals(1, lotto1.getSameBonusLottoNumberCount(lotto2.getNumbers()));
    }
}
