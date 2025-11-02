package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.config.LottoConfig;
import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class WinningLottoTest {

    private Lotto winningNumbers;

    @BeforeEach
    void setUp() {
        winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    @DisplayName("유효한 당첨 번호와 보너스 번호로 생성한다")
    void createWinningLotto_Success() {
        // given
        int validBonusNumber = 7;

        // when & then
        assertThatCode(() -> new WinningLotto(winningNumbers, validBonusNumber))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    void createWinningLotto_ShouldThrowException_WhenBonusIsDuplicate() {
        // given
        int duplicateBonusNumber = 6; // 당첨 번호 6과 중복
        String expectedMessage = ErrorMessage.DUPLICATE_BONUS_NUMBER.getMessage();

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, duplicateBonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(expectedMessage);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46}) // 1~45 범위를 벗어나는 값
    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    void createWinningLotto_ShouldThrowException_WhenBonusIsOutOfRange(int outOfRangeBonusNumber) {
        // given
        String expectedMessage = ErrorMessage.INVALID_LOTTO_NUMBER_RANGE.getMessage(
                outOfRangeBonusNumber,
                LottoConfig.MIN_NUMBER.getValue(),
                LottoConfig.MAX_NUMBER.getValue()
        );

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, outOfRangeBonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(expectedMessage);
    }
}
