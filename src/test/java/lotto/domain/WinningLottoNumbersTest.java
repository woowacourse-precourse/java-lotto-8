package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoNumbersTest {

    @DisplayName("constructor(): 1~45사이의 숫자를 가진 로또 볼을 생성한다.")
    @Test
    void constructor_winning_lotto_numbers_success() throws Exception {
        //given
        Lotto winningLotto = Lotto.ofInts(8, 21, 23, 41, 42, 43);
        LottoBall lottoBall = LottoBall.of(45);

        //when && then
        assertThatCode(() -> new WinningLottoNumbers(winningLotto, lottoBall))
                .doesNotThrowAnyException();

    }

    @DisplayName("validateBonusNotInLotto(): 당첨 번호가 보너스 번호와 중복된 경우")
    @Test
    void validateBonusNotInLotto_winning_lotto_numbers_fail() throws Exception {
        //given
        Lotto winningLotto = Lotto.ofInts(8, 21, 23, 41, 42, 43);
        LottoBall lottoBall = LottoBall.of(43);

        String exceptionMessage = "[ERROR] 보너스 번호는 당첨 번호와 중복으로 사용할 수 없습니다.";

        //when && then
        assertThatThrownBy(() -> new WinningLottoNumbers(winningLotto, lottoBall))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }
}