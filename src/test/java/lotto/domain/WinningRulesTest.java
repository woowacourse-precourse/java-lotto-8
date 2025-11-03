package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class WinningRulesTest {

    @Test
    @DisplayName("6개 일치인 경우 1등")
    void 여섯_개_일치인_경우_1등() {
        assertThat(WinningRules.valueOf(6, false)).isEqualTo(WinningRules.FIRST);
        assertThat(WinningRules.valueOf(6, true)).isEqualTo(WinningRules.FIRST);
    }

    @Test
    @DisplayName("5개와 보너스 일치인 경우 2등")
    void 다섯_개와_보너스_일치인_경우_2등() {
        assertThat(WinningRules.valueOf(5, true)).isEqualTo(WinningRules.SECOND);
    }

    @Test
    @DisplayName("5개 일치와 보너스 불일치인 경우 3등")
    void 다섯_개_일치와_보너스_불일치인_경우_3등() {
        assertThat(WinningRules.valueOf(5, false)).isEqualTo(WinningRules.THIRD);
    }

    @Test
    @DisplayName("4개 일치인 경우 4등")
    void 네_개_일치인_경우_4등() {
        assertThat(WinningRules.valueOf(4, false)).isEqualTo(WinningRules.FOURTH);
        assertThat(WinningRules.valueOf(4, true)).isEqualTo(WinningRules.FOURTH);
    }

    @Test
    @DisplayName("3개 일치인 경우 5등")
    void 세_개_일치인_경우_3등() {
        assertThat(WinningRules.valueOf(3, false)).isEqualTo(WinningRules.FIFTH);
        assertThat(WinningRules.valueOf(3, true)).isEqualTo(WinningRules.FIFTH);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, -1})
    @DisplayName("3개 미만 일치인 경우 낙첨")
    void 세_개_미만_일치인_경우_낙첨(int matchCount) {
        assertThat(WinningRules.valueOf(matchCount, false)).isEqualTo(WinningRules.NO_WIN);
        assertThat(WinningRules.valueOf(matchCount, true)).isEqualTo(WinningRules.NO_WIN);
    }
}
