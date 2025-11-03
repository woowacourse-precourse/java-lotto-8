package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import lotto.constants.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {
    private Lotto winningNumbers;

    @BeforeEach
    void setUp() {
        winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    void createWithDuplicatedBonusNumber() {
        // given
        int bonusNumber = 6; // 중복

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.BONUS_NUMBER_DUPLICATED.getMessage());
    }

    @Test
    @DisplayName("보너스 번호가 범위를 벗어나면 예외가 발생한다.")
    void createWithInvalidRangeBonusNumber() {
        // given
        int bonusNumber = 46; // 범위 밖

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBER_OUT_OF_RANGE.format(1, 45));
    }

    @Test
    @DisplayName("checkRank가 올바른 등수를 반환하는지 확인한다.")
    void checkRank() {
        // given
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        Lotto secondPlaceLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        Lotto thirdPlaceLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        // when
        Rank rank2 = winningLotto.checkRank(secondPlaceLotto);
        Rank rank3 = winningLotto.checkRank(thirdPlaceLotto);

        // then
        assertThat(rank2).isEqualTo(Rank.SECOND);
        assertThat(rank3).isEqualTo(Rank.THIRD);
    }
}