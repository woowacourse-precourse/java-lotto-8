package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoNumberTest {
    @Test
    @DisplayName("로또 번호 객체를 생성한다.")
    void 로또_번호_객체_생성() {
        LottoNumber lottoNumber = new LottoNumber(6);
        assertThat(lottoNumber).isNotNull();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 47})
    @DisplayName("로또 번호가 1 ~ 45 사이의 값인지 검증한다.")
    void 로또_번호_범위_검증(int number) {
        assertThatThrownBy(() -> new LottoNumber(number))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
