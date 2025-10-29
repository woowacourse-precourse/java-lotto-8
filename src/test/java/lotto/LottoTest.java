package lotto;

import lotto.service.Lotto;
import lotto.service.LottoResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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
    void 로또_객체의_게터를_호출하면_로또_번호_리스트를_반환한다() {
        List<Integer> lottoNumber = List.of(1,2,3,4,5,6);
        Lotto lotto = new Lotto(lottoNumber);
        assertThat(lotto.getNumbers()).isEqualTo(lottoNumber);
    }

    @Test
    void 로또_객체_번호와_당첨_번호가_모두_같은_경우_1위룰_반환한다() {
        List<Integer> lottoNumber = List.of(1,2,3,4,5,6);
        Lotto lotto = new Lotto(lottoNumber);
        assertThat(lotto.getLottoResult(lottoNumber, 7))
                .isEqualTo(LottoResult.FIRST);
    }

    @Test
    void 로또_객체_번호와_당첨_번호가_모두_다른_경우_순위_밖에_해당한다() {
        List<Integer> lottoNumber = List.of(1,2,3,4,5,6);
        List<Integer> winningNumber = List.of(7,8,9,10,11,12);
        Lotto lotto = new Lotto(lottoNumber);
        assertThat(lotto.getLottoResult(winningNumber, 7))
                .isEqualTo(LottoResult.NONE);
    }
}
