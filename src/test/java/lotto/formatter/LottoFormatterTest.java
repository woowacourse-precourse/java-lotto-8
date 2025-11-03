package lotto.formatter;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoFormatterTest {

    @Test
    @DisplayName("Lotto 객체를 [1, 2, 3, 4, 5, 6] 형식의 문자열로 포맷한다")
    void shouldReturnFormattedString_whenLottoIsProvided() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        String formatted = LottoFormatter.format(lotto);

        // then
        assertThat(formatted).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }
}
