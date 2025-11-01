package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class WinnerNumberTest {
    @Test
    void 당첨_번호_생성() {
        WinnerNumber winnerNumber = new WinnerNumber(Lotto.from(List.of(1, 2, 3, 4, 5, 6)), new LottoNumber(7));
        assertThat(winnerNumber).isNotNull();
    }
}
