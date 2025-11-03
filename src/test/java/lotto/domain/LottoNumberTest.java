
package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class LottoNumberTest {
    private static final String VALID_NUMBER = "1";
    private static final String TOO_BIG_NUMBER = "46";
    private static final String TOO_SMALL_NUMBER = "0";
    private static final String NOT_NUMBER = "a";
    private static final String BLANK = "";

    @Test
    void 문자열를_매개변수로_받아_로또번호를_생성한다() {
        LottoNumber lottoNumber = LottoNumber.from(VALID_NUMBER);

        assertThat(lottoNumber).isEqualTo(LottoNumber.from(VALID_NUMBER));
    }

    @Test
    void 범위_보다_큰_숫자가_들어오면_예외를_던진다() {
        assertThatThrownBy(() -> LottoNumber.from(TOO_BIG_NUMBER))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 까지의 번호여야 합니다");
    }

    @Test
    void 범위_보다_작은_숫자가_들어오면_예외를_던진다() {
        assertThatThrownBy(() -> LottoNumber.from(TOO_SMALL_NUMBER))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 까지의 번호여야 합니다");
    }

    @Test
    void 숫자가_아닌_문자가_들어오면_예외를_던진다() {
        assertThatThrownBy(() -> LottoNumber.from(NOT_NUMBER))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 숫자여야 합니다");
    }

    @Test
    void 공백이_들어오면_예외를_던진다() {
        assertThatThrownBy(() -> LottoNumber.from(BLANK))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 공백일 수 없습니다");
    }
}

