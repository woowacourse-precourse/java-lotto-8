package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoBallTest {

    @DisplayName("constructor(): 1~45사이의 숫자를 가진 로또 볼을 생성한다.")
    @ParameterizedTest
    @ValueSource(ints = {1, 5, 45})
    void constructor_lotto_ball_success(int input) throws Exception {
        //given
        LottoBall lottoBall = LottoBall.of(input);

        //when && then
        assertThat(lottoBall.getNumber()).isEqualTo(input);
    }

    @DisplayName("validateRange(): 1~45사이의 숫자가 아닌 경우")
    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void validateRange_lotto_ball_fail(int input) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 로또 공은 1~45 사이의 숫자만 가능합니다.";

        //when && then
        assertThatThrownBy(() -> LottoBall.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }
    
    @DisplayName("validateNonBlank() : 로또 볼에 빈 문자열이 들어가는 경우")
    @ParameterizedTest
    @ValueSource(strings = {"", "    "})
    void validateNonBlank_lotto_ball_fail(String amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 로또 공은 비어있거나 공백일 수 없습니다.";

        //when && then
        assertThatThrownBy(() -> LottoBall.parse(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }

    @DisplayName("validateDigits() : 로또 볼에 문자가 들어가는 경우")
    @ParameterizedTest
    @ValueSource(strings = {"1e", "one", ";"})
    void validateDigits_lotto_ball_fail(String amount) throws Exception {
        //given
        String exceptionMessage = "[ERROR] 로또 공은 문자를 입력할 수 없습니다.";

        //when //then
        assertThatThrownBy(() -> LottoBall.parse(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(exceptionMessage);
    }
}