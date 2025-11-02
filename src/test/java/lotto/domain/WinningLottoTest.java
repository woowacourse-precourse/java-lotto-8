package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.exception.ErrorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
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

    @DisplayName("당첨 로또 비교 (1순위 ~ 6순위)")
    @CsvSource(value = {
            "10,11,12,13,14,15:1",      // 6개 일치
            "11,12,13,14,15,16:2",      // 5개 일치
            "12,13,14,15,16,17:3",      // 4개 일치
            "13,14,15,16,17,18:4",      // 3개 일치
            "14,15,16,17,18,19:5",      // 2개 일치
            "15,16,17,18,19,20:6",      // 1개 일치
            "16,17,18,19,20,21:0"       // 0개 일치
    }, delimiter = ':')
    void judgeLottoTest(String numbers, int prize) {
        // given
        // when
        // then
    }

}