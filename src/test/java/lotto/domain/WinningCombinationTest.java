package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class WinningCombinationTest {

    @Test
    void 팩토리메서드_of로_인스턴스를_생성한다() {
        // given
        Lotto lotto = Lotto.from("1,2,3,4,5,6");
        LottoNumber BonusNumber = LottoNumber.from("7");

        // when
        WinningCombination winningCombination = WinningCombination.of(lotto, BonusNumber);

        // then
        assertThat(winningCombination).isNotNull();
    }

}