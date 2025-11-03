package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import lotto.exception.ErrorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class WinningLottoTest {

    @DisplayName("당첨 로또 생성 성공")
    @Test
    void winningLottoTest() {
        // given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Integer bonusNumber = 10;

        // when & then
        assertThatCode(() -> new WinningLotto(winningLotto, bonusNumber))
                .doesNotThrowAnyException();
    }

    @DisplayName("당첨 로또 생성 실패 - 보너스 점수가 올바르지 않으면 예외 발생")
    @ParameterizedTest
    @ValueSource(ints = {
            -1,     // 음수
            0,      // 0
            46      // 45 초과
    })
    void invalidBonusExceptionTest(int bonusNumber) {
        // given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_BONUS_NUMBER.getMessage());
    }

    @DisplayName("당첨 로또 생성 실패 - 당첨 번호와 보너스 번호가 중복")
    @Test
    void duplicatedBonusException() {
        // given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Integer bonusNumber = 1;

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.DUPLICATED_BONUS_NUMBER.getMessage());
    }
}
