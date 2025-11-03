package lotto.domain;

import lotto.common.ErrorMessage;
import lotto.common.LottoRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoTest {

    private final List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
    private final int bonusNumber = 7;

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.LOTTO_NUMBER_SIZE.getMessage());
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.LOTTO_NUMBER_DUPLICATED.getMessage());
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
    @Test
    void 일등당첨_테스트() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        Lotto lotto = new Lotto(numbers);
        assertThat(lotto.calculateLottoRank(winningNumbers, bonusNumber))
                .isEqualTo(LottoRank.FIRST);
    }

    @Test
    void 이등당첨_테스트() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, bonusNumber);
        Lotto lotto = new Lotto(numbers);
        assertThat(lotto.calculateLottoRank(winningNumbers, bonusNumber))
                .isEqualTo(LottoRank.SECOND);
    }

    @Test
    void 꽝_테스트() {
        List<Integer> numbers = List.of(11, 12, 13, 14, 15, bonusNumber);
        Lotto lotto = new Lotto(numbers);
        assertThat(lotto.calculateLottoRank(winningNumbers, bonusNumber))
                .isEqualTo(LottoRank.MISS);
    }
}
