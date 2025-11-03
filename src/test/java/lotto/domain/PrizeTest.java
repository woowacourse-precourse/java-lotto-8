package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class PrizeTest {

    @Test
    @DisplayName("getPrintablePrize는 천 단위 구분 기호(,)가 포함된 문자열을 반환한다")
    void getPrintablePrize_returnsFormattedString() {
        assertThat(Prize.second.getPrintablePrize()).isEqualTo("30,000,000");
        assertThat(Prize.fifth.getPrintablePrize()).isEqualTo("5,000");
    }

}