package lotto;

import lotto.domain.WinningResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class WinningResultTest {

    @DisplayName("일치 개수와 보너스 여부에 따라 알맞은 등수가 반환된다.")
    @Test
    void from_매핑_검증() {
        assertThat(WinningResult.from(6, false)).isEqualTo(WinningResult.SIX);
        assertThat(WinningResult.from(5, true)).isEqualTo(WinningResult.FIVE_BONUS);
        assertThat(WinningResult.from(5, false)).isEqualTo(WinningResult.FIVE);
        assertThat(WinningResult.from(4, false)).isEqualTo(WinningResult.FOUR);
        assertThat(WinningResult.from(3, false)).isEqualTo(WinningResult.THREE);
        assertThat(WinningResult.from(2, false)).isEqualTo(WinningResult.MISS);
        assertThat(WinningResult.from(0, false)).isEqualTo(WinningResult.MISS);
    }

    @DisplayName("각 등수의 상금이 올바르게 설정되어 있다.")
    @Test
    void 상금_값_검증() {
        assertThat(WinningResult.THREE.getPrice()).isEqualTo(5_000);
        assertThat(WinningResult.FOUR.getPrice()).isEqualTo(50_000);
        assertThat(WinningResult.FIVE.getPrice()).isEqualTo(1_500_000);
        assertThat(WinningResult.FIVE_BONUS.getPrice()).isEqualTo(30_000_000);
        assertThat(WinningResult.SIX.getPrice()).isEqualTo(2_000_000_000);
    }
}