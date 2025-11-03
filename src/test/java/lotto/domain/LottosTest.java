package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosTest {


    @DisplayName("전체 로또 당첨 확인 테스트")
    @Test
    void judgeAllTest() {
        // given
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),       // 1등
                new Lotto(List.of(2, 3, 4, 5, 6, 45)),      // 2등
                new Lotto(List.of(2, 3, 4, 5, 6, 7)),       // 3등
                new Lotto(List.of(10, 11, 12, 13, 14, 15))  // 당첨 X
        ));

        Lotto winnningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 45;
        WinningLotto winningLotto = new WinningLotto(winnningLotto, bonusNumber);

        // when
        lottos.judgeAll(winningLotto);

        assertThat(LottoPrize.FIRST_PRIZE.getWinningCount()).isEqualTo(1);
        assertThat(LottoPrize.SECOND_PRIZE.getWinningCount()).isEqualTo(1);
        assertThat(LottoPrize.THIRD_PRIZE.getWinningCount()).isEqualTo(1);
        assertThat(LottoPrize.FOURTH_PRIZE.getWinningCount()).isEqualTo(0);
        assertThat(LottoPrize.FIFTH_PRIZE.getWinningCount()).isEqualTo(0);
        assertThat(LottoPrize.NONE.getWinningCount()).isEqualTo(1);
    }
}