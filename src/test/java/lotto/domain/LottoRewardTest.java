package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoRewardTest {
    @Test
    @DisplayName("맞은 번호 갯수와 보너스 번호 일치를 확인해 몇 등인지 확인한다.")
    void 로또_당첨_확인() {
        assertThat(LottoReward.of(6, true)).isEqualTo(LottoReward.FIRST);
        assertThat(LottoReward.of(5, true)).isEqualTo(LottoReward.SECOND);
        assertThat(LottoReward.of(5, false)).isEqualTo(LottoReward.THIRD);
    }
}
