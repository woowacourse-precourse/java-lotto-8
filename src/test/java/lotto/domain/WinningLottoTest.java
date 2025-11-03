package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("WinningLotto 단위 테스트")
public class WinningLottoTest {
    @Nested
    @DisplayName("WinningLotto 객체 생성은")
    class WinningLottoCreation {

        private final Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        @Test
        @DisplayName("당첨 번호와 중복되지 않는 보너스 번호로 성공해야 한다.")
        void createWinningLotto_Success() {
            int bonusNumber = 7;
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);
            assertThat(winningLotto).isNotNull();
        }

        @Test
        @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
        void createWinningLotto_Fail_DuplicateBonus() {
            int duplicateBonusNumber = 6;

            assertThatThrownBy(() -> new WinningLotto(winningNumbers, duplicateBonusNumber))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    @Nested
    @DisplayName("calculateRank 메서드는")
    class CalculateRank {

        private final Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        private final int bonusNumber = 7;
        private final WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        @Test
        @DisplayName("Lotto.compare를 정확히 호출하여 2등(SECOND)을 반환한다.")
        void calculateRank_ReturnsSecond() {
            Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
            Rank rank = winningLotto.calculateRank(userLotto);
            assertThat(rank).isEqualTo(Rank.SECOND);
        }

        @Test
        @DisplayName("Lotto.compare를 정확히 호출하여 3등(THIRD)을 반환한다.")
        void calculateRank_ReturnsThird() {
            Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
            Rank rank = winningLotto.calculateRank(userLotto);
            assertThat(rank).isEqualTo(Rank.THIRD);
        }

        @Test
        @DisplayName("Lotto.compare를 정확히 호출하여 꽝(MISS)을 반환한다.")
        void calculateRank_ReturnsMiss() {
            Lotto userLotto = new Lotto(List.of(10, 11, 12, 13, 14, 15));
            Rank rank = winningLotto.calculateRank(userLotto);
            assertThat(rank).isEqualTo(Rank.MISS);
        }
    }
}
