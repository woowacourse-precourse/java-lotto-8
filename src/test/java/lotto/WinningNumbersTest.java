package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningNumbersTest {
    @DisplayName("로또 한 장과 메인 번호의 일치 개수를 센다.")
    @Test
    void 메인_번호_일치_개수_비교_테스트() {
        // given
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto main = new Lotto(List.of(1, 2, 3, 4, 15, 16));
        WinningNumbers winning = new WinningNumbers(main, 45);

        // when
        int matchedNumberCount = winning.countMatchedMainNumbers(userLotto);

        // then
        assertThat(matchedNumberCount).isEqualTo(4);
    }

    @DisplayName("사용자 로또에 보너스 번호가 포함되어 있는지 확인한다.")
    @Test
    void 보너스_번호_일치_테스트() {
        // given
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 45));
        Lotto main = new Lotto(List.of(10, 11, 12, 13, 14, 15));
        WinningNumbers winning = new WinningNumbers(main, 45);

        // when
        boolean hasBonus = winning.isBonusNumberMatched(userLotto);

        // then
        assertThat(hasBonus).isTrue();
    }

    @DisplayName("사용자 로또에 보너스 번호가 포함되어 있지 않은지 확인한다.")
    @Test
    void 보너스_번호_불일치_테스트() {
        // given
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto main = new Lotto(List.of(10, 11, 12, 13, 14, 15));
        WinningNumbers winning = new WinningNumbers(main, 45);

        // when
        boolean hasBonus = winning.isBonusNumberMatched(userLotto);

        // then
        assertThat(hasBonus).isFalse();
    }
}
