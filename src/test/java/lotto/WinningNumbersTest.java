package lotto;

import lotto.domain.Lotto;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningNumbersTest {
    @DisplayName("보너스 번호가 1-45 범위를 벗어나면 예외")
    @ParameterizedTest(name = "보너스={0}")
    @ValueSource(ints = {0, 46, -1})
    void 보너스번호_범위_예외(int bonus) {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), bonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복이면 예외")
    @Test
    void 보너스번호_중복_예외() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복되지 않아야");
    }

    @DisplayName("matchCount: 티켓과의 일치 개수를 반환")
    @Test
    void matchCount_정상() {
        var winning = new WinningNumbers(List.of(1,2,3,4,5,6), 7);

        var ticket3 = new Lotto(List.of(1,2,3,7,11,12)); // bonus 일치는 matchCount에 포함 안됨
        var ticket6 = new Lotto(List.of(1,2,3,4,5,6));

        assertThat(winning.matchCount(ticket3)).isEqualTo(3);
        assertThat(winning.matchCount(ticket6)).isEqualTo(6);
    }

    @DisplayName("isBonusMatched: 티켓이 보너스 번호를 포함하는지 반환")
    @Test
    void 보너스_일치여부() {
        var winning = new WinningNumbers(List.of(1,2,3,4,5,6), 7);

        var withBonus = new Lotto(List.of(1,2,3,4,5,7));
        var withoutBonus = new Lotto(List.of(10,11,12,13,14,15));

        assertThat(winning.isBonusMatched(withBonus)).isTrue();
        assertThat(winning.isBonusMatched(withoutBonus)).isFalse();
    }
}