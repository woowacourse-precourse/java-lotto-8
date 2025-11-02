package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.enums.WinningRank;
import lotto.model.Lotto;
import lotto.model.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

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

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
    @Nested
    @DisplayName("로또 번호와 당첨 번호를 비교해서 등수를 반환한다.")
    class MatchWinning {

        @Test
        void firstMatch() {
            // given
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            List<Integer> winningNumber = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 7;
            WinningNumbers winningNumbers = new WinningNumbers(winningNumber, bonusNumber);

            // when
            WinningRank winningRank = lotto.match(winningNumbers);

            //then
            assertThat(winningRank).isEqualTo(WinningRank.FIRST);
        }

        @Test
        void secondMatch() {
            // given
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
            List<Integer> winningNumber = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 7;
            WinningNumbers winningNumbers = new WinningNumbers(winningNumber, bonusNumber);

            // when
            WinningRank winningRank = lotto.match(winningNumbers);

            //then
            assertThat(winningRank).isEqualTo(WinningRank.SECOND);
        }

        @Test
        void thirdMatch() {
            // given
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 16));
            List<Integer> winningNumber = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 7;
            WinningNumbers winningNumbers = new WinningNumbers(winningNumber, bonusNumber);

            // when
            WinningRank winningRank = lotto.match(winningNumbers);

            //then
            assertThat(winningRank).isEqualTo(WinningRank.THIRD);
        }

        @Test
        void fourthMatch() {
            // given
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 15, 16));
            List<Integer> winningNumber = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 7;
            WinningNumbers winningNumbers = new WinningNumbers(winningNumber, bonusNumber);

            // when
            WinningRank winningRank = lotto.match(winningNumbers);

            //then
            assertThat(winningRank).isEqualTo(WinningRank.FOURTH);
        }

        @Test
        void fifthMatch() {
            // given
            Lotto lotto = new Lotto(List.of(1, 2, 3, 14, 15, 16));
            List<Integer> winningNumber = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 7;
            WinningNumbers winningNumbers = new WinningNumbers(winningNumber, bonusNumber);

            // when
            WinningRank winningRank = lotto.match(winningNumbers);

            //then
            assertThat(winningRank).isEqualTo(WinningRank.FIFTH);
        }

        @Test
        void notMatch() {
            // given
            Lotto lotto = new Lotto(List.of(1, 2, 13, 14, 15, 16));
            List<Integer> winningNumber = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 7;
            WinningNumbers winningNumbers = new WinningNumbers(winningNumber, bonusNumber);

            // when
            WinningRank winningRank = lotto.match(winningNumbers);

            //then
            assertThat(winningRank).isEqualTo(WinningRank.NONE);
        }
    }
}
