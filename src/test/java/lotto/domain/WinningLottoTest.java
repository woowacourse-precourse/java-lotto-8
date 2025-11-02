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

    static Stream<Arguments> lottoAndPrize() {
        return Stream.of(
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 5, 6)), LottoPrize.FIRST_PRIZE),
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 5, 45)), LottoPrize.SECOND_PRIZE),
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 5, 11)), LottoPrize.THIRD_PRIZE),
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 11, 12)), LottoPrize.FOURTH_PRIZE),
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 4, 11, 45)), LottoPrize.FOURTH_PRIZE), // 보너스 번호가 포함돼도 4등
                Arguments.arguments(new Lotto(List.of(1, 2, 3, 11, 12, 13)), LottoPrize.FIFTH_PRIZE),
                Arguments.arguments(new Lotto(List.of(1, 2, 11, 12, 13, 14)), LottoPrize.NONE),
                Arguments.arguments(new Lotto(List.of(1, 11, 12, 13, 14, 15)), LottoPrize.NONE),
                Arguments.arguments(new Lotto(List.of(11, 12, 13, 14, 15, 16)), LottoPrize.NONE)
        );
    }

    @DisplayName("당첨 로또 비교 (1순위 ~ 5순위, 당첨 안됨)")
    @ParameterizedTest
    @MethodSource("lottoAndPrize")
    void judgeLottoTest(Lotto lotto, LottoPrize expected) {
        // given
        Lotto targetLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Integer bonusNumber = 45;
        WinningLotto winningLotto = new WinningLotto(targetLotto, bonusNumber);

        // when
        LottoPrize prize = winningLotto.judge(lotto);

        // then
        assertThat(prize).isEqualTo(expected);
    }
}