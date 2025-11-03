package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultTest {
    @Test
    @DisplayName("로또 결과 객체를 생성한다.")
    void 로또_결과_생성() {
        Lottos lottos = new Lottos(
                List.of(Lotto.from(List.of(1, 2, 3, 4, 5, 6)), Lotto.from(List.of(2, 4, 5, 6, 7, 8))));
        WinnerNumber winnerNumber = new WinnerNumber(Lotto.from(List.of(1, 2, 3, 4, 5, 6)), new LottoNumber(7));
        LottoResult lottoResult = new LottoResult(lottos.compareWinnerNumbers(winnerNumber));
        assertThat(lottoResult).isNotNull();
    }
}
