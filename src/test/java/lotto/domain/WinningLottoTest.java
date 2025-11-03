package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생해야 한다")
    void shouldThrowException_whenBonusNumberIsDuplicated() {
        // given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoNumber bonusNumber = new LottoNumber(3);

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨 번호 일치 개수와 보너스 번호 일치 여부를 올바르게 반환해야 한다")
    void shouldReturnCorrectMatchResult_givenUserLotto() {
        // given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoNumber bonusNumber = new LottoNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        Lotto userLotto1 = new Lotto(List.of(1, 2, 3, 8, 9, 10)); // 3개 일치
        Lotto userLotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 7));  // 5개 일치 + 보너스 일치

        // when
        WinningLotto.MatchResult result1 = winningLotto.match(userLotto1);
        WinningLotto.MatchResult result2 = winningLotto.match(userLotto2);

        // then
        assertThat(result1.matchCount()).isEqualTo(3);
        assertThat(result1.bonusMatch()).isFalse();

        assertThat(result2.matchCount()).isEqualTo(5);
        assertThat(result2.bonusMatch()).isTrue();
    }
}
