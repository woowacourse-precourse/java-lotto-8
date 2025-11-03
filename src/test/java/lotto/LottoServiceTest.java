package lotto;

import lotto.domain.Result;
import lotto.domain.WinningNumbers;
import lotto.service.LottoService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoServiceTest {

    @Test
    void 구입금액_유효성() {
        LottoService s = new LottoService();
        assertThatThrownBy(() -> s.issue(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> s.issue(1500)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 발행_장수_검증() {
        LottoService s = new LottoService();
        var tickets = s.issue(2_000);
        assertThat(tickets).hasSize(2);
    }

    @Test
    void 평가_집계_호출_가능() {
        LottoService s = new LottoService();
        var tickets = s.issue(1_000);
        WinningNumbers w = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        Result r = s.evaluate(tickets, w);
        assertThat(r.counts()).isNotEmpty(); // 랜덤이라 등수 단정은 하지 않음
    }
}
