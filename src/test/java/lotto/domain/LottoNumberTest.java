package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoNumberTest {
    @Test
    @DisplayName("유효한 숫자를 입력하면 정상 생성")
    void validNumberCreatesLottoNumber() {
        LottoNumber lottoNumber = LottoNumber.from(1);
        assertThat(lottoNumber).isEqualTo(LottoNumber.from(1));
    }

}