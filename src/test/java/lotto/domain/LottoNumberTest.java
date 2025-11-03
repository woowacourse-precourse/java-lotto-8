package lotto.domain;

import lotto.constant.LottoMessages;
import lotto.constant.LottoRules;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class LottoNumberTest {
    @Test
    @DisplayName("유효한 숫자를 입력하면 정상 생성")
    void createLottoNumber() {
        LottoNumber lottoNumber = LottoNumber.from(1);
        assertThat(lottoNumber).isEqualTo(LottoNumber.from(1));
    }

    @Test
    @DisplayName("범위 밖 숫자(0,46) 입력하면 예외 발생")
    void validNumber() {
        assertThatThrownBy(() -> LottoNumber.from(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoMessages.lottoNumberRangeError(
                        LottoRules.MIN_NUMBER,
                        LottoRules.MAX_NUMBER
                ));

        assertThatThrownBy(() -> LottoNumber.from(46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoMessages.lottoNumberRangeError(
                        LottoRules.MIN_NUMBER,
                        LottoRules.MAX_NUMBER
                ));
    }

}