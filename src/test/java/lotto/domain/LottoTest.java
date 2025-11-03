package lotto.domain;

import lotto.dto.MatchCount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static lotto.enums.ErrorMessages.WINNING_NUMBER_NOT_DUPLICATE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    @DisplayName("[ERROR] 로또 번호의 개수가 6개가 넘어가면 예외가 발생한다")
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("[ERROR] 로또 번호에 중복된 숫자가 있으면 예외가 발생한다")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("[SUCCESS] 로또 번호가 6개이면 정상적으로 생성된다")
    void createLotto_success_whenSizeIsSix() {
        // given
        List<Integer> numbers = List.of(6, 1, 3, 2, 5, 4);

        // when
        Lotto lotto = new Lotto(numbers);

        // then
        assertThat(lotto.toString()).isEqualTo("[1, 2, 3, 4, 5, 6]\n");
    }

    @Test
    @DisplayName("[ERROR] 로또 번호가 6개가 아니면 예외가 발생한다")
    void createLotto_fail_whenSizeIsNotSix() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5); // 5개

        // when & then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(WINNING_NUMBER_NOT_DUPLICATE.getMessage());
    }

    @Test
    @DisplayName("[SUCCESS] 당첨 번호와 일치 개수와 보너스 일치 여부를 올바르게 계산한다 - 보너스 번호 포함")
    void checkWinningMatches_withBonusMatched() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 7, 8, 9));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);

        // when
        MatchCount result = lotto.checkWinningMatches(winningNumber);

        // then
        assertThat(result.matchNum()).isEqualTo(3);      // 1,2,3 일치
        assertThat(result.isBonusMatched()).isTrue();    // 7 포함
    }

    @Test
    @DisplayName("[SUCCESS] 당첨 번호와 일치 개수와 보너스 일치 여부를 올바르게 계산한다 - 보너스 번호 미포함")
    void checkWinningMatches_withoutBonusMatched() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);

        // when
        MatchCount result = lotto.checkWinningMatches(winningNumber);

        // then
        assertThat(result.matchNum()).isEqualTo(3);       // 1,2,3 일치
        assertThat(result.isBonusMatched()).isFalse();    // 7 미포함
    }
}