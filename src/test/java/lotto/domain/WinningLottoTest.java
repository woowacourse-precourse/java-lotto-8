package lotto.domain;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {

    @Test
    void winningLotto_Success() {
        assertThatCode(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7))
                .doesNotThrowAnyException();
    }

    @Test
    void winningLotto_FailBonusNumberRange() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다");
    }

    @Test
    void winningLotto_FailBonusNumberDuplicate() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 4))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다");
    }

    @Test
    void checkWinning() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLottoFirst = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto userLottoSecond = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        Rank rankFirst = winningLotto.checkWinning(userLottoFirst);
        Rank rankSecond = winningLotto.checkWinning(userLottoSecond);

        assertThat(rankFirst).isEqualTo(Rank.FIRST);
        assertThat(rankSecond).isEqualTo(Rank.SECOND);
    }
}
