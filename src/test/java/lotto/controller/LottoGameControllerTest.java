package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoConfig;
import lotto.utils.LottoInputProcessor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoGameControllerTest {

    @DisplayName("문자열을 숫자로 변환 시 숫자가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "1000j", " "})
    void parseInput_notNumber_throwsException(String input) {
        assertThatThrownBy(() -> LottoInputProcessor.parseInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자만 입력 가능합니다.");
    }

    @DisplayName("로또 구입 금액이 1000원 미만이면 예외가 발생한다.")
    @Test
    void validateMoney_lessThanLottoPrice_throwsException() {
        assertThatThrownBy(() -> LottoInputProcessor.validateMoney(500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 금액이 너무 적습니다.");
    }

    @DisplayName("당첨 번호 입력 시 콤마(,)로 구분되지 않으면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1 2 3 4 5 6", "123456"})
    void splitByComma_notContainsComma_throwsException(String input) {
        assertThatThrownBy(() -> LottoInputProcessor.splitByComma(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 콤마(,)로 구분되어야 합니다.");
    }

    @DisplayName("당첨 번호 토큰 개수가 6개가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5", "1,2,3,4,5,6,7"})
    void validateTokens_invalidCount_throwsException(String input) {
        String[] tokens = input.split(",");
        assertThatThrownBy(() -> LottoInputProcessor.validateTokens(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format("[ERROR] 로또 번호는 %d개여야 합니다.", LottoConfig.LOTTO_NUMBER_COUNT));
    }

    @DisplayName("당첨 번호 토큰에 숫자가 아닌 문자가 포함되면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,a", "1,2,3,4,5, "})
    void validateTokens_containsNonNumeric_throwsException(String input) {
        String[] tokens = input.split(",");
        assertThatThrownBy(() -> LottoInputProcessor.validateTokens(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 숫자와 콤마(,)만 입력 가능합니다.");
    }

    @DisplayName("유효한 당첨 번호 문자열로 Lotto 객체 생성이 가능하다.")
    @Test
    void createLottoFromInput_validInput_createsLotto() {
        String input = "1,2,3,4,5,6";
        Lotto lotto = LottoInputProcessor.createLottoFromInput(input);
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}