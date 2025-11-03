package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningNumbersTest {

    @Test
    void 일등_당첨이_정상적으로_계산됨(){
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(Set.of(1, 2, 3, 4, 5, 6), 7);

        // when
        LottoPrize result = winningNumbers.matchedResult(lotto);

        // then
        assertThat(result)
            .isEqualTo(LottoPrize.FIRST);
    }

    @Test
    void 이등_당첨이_정상적으로_계산됨(){
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        WinningNumbers winningNumbers = new WinningNumbers(Set.of(1, 2, 3, 4, 5, 6), 7);

        // when
        LottoPrize result = winningNumbers.matchedResult(lotto);

        // then
        assertThat(result)
            .isEqualTo(LottoPrize.SECOND);
    }
}