package lotto.model;

import lotto.model.service.NumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;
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

    @Test
    void 로또_번호가_1부터_45가_아니면_예외발생() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 100)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또를_생성하면_오름차순으로_저장(){
        // given
        Lotto lotto = new Lotto(Arrays.asList(3,26,4,1,45,9));
        List<Integer> sortedNumber = Arrays.asList(1,3,4,9,26,45);

        // when
        List<Integer> lottoNumber = lotto.getNumbers();

        // then
        assertEquals(lottoNumber, sortedNumber);
    }

    @Test
    void 로또를_생성하면_6개_번호_저장(){
        // given
        Lotto lotto = new Lotto(NumberGenerator.generateNumbers());

        // when
        List<Integer> lottoNumber = lotto.getNumbers();

        // then
        assertThat(lottoNumber).hasSize(6);
    }
}
