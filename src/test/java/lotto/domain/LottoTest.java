package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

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

    @DisplayName("유효한 입력이 들어오면 로또 객체를 생성한다")
    @Test
    void createLotto() {
        List<Integer> lottoNumbers = List.of(1, 2, 3, 4, 5, 6);
        Lotto newLotto = new Lotto(lottoNumbers);
        assert (newLotto).getNumbers().equals(lottoNumbers);
    }

    @DisplayName("로또 번호는 오름차순으로 정렬한다")
    @Test
    void sortLottoNumber() {
        List<Integer> unsortedLottoNumbers = List.of(10, 33, 3, 9, 13, 26);
        Lotto lotto = new Lotto(unsortedLottoNumbers);
        List<Integer> sortedLottoNumbers = lotto.getNumbers();
        assertThat(sortedLottoNumbers).isSorted();
    }
}
