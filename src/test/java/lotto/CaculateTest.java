package lotto;

import lotto.Service.Caculate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CaculateTest {
    @DisplayName("통계와 수익률 계산")
    @Test
    void 통계와_수익률_계산() {
        // 1등부터 5등까지 로또 번호를 생성한다.
        Lotto a = new Lotto(List.of(1, 2, 3, 10, 11, 12)); // 3개 일치
        Lotto b = new Lotto(List.of(1, 2, 3, 4, 11, 12));  // 4개 일치
        Lotto c = new Lotto(List.of(1, 2, 3, 4, 5, 12));   // 5개
        Lotto d = new Lotto(List.of(1, 2, 3, 4, 5, 7));    // 5개 + 보너스(7)
        Lotto e = new Lotto(List.of(1, 2, 3, 4, 5, 6));    // 6개

        int[] counts = Caculate.winningStatistics(
                List.of(a, b, c, d, e),
                List.of(1, 2, 3, 4, 5, 6),
                7
        );
        // [3,4,5,5+보너스,6] 통계 결과 확인
        assertThat(counts).containsExactly(1, 1, 1, 1, 1);

        float rate = Caculate.ProfitRate(5, counts); // 5장 구매 시 수익률 계산
        // 상금 합: 5천 + 5만 + 150만 + 3천만 + 20억 = 2,031,555,000
        // 수익률: (2,031,555,000 / 5,000) * 100 = 40,631,100%
        assertThat(rate).isCloseTo(40_631_100f, within(0.1f));
    }
}


