package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

import java.util.List;

class WinningLottoTest {

    @DisplayName("보너스번호가 당첨번호와 중복이면 예외가 발생한다.")
    @Test
    void 보너스번호가_당첨번호와_중복이면_예외() {
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningLotto(winning, 3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @DisplayName("당첨번호와 사용자번호 비교 정확성을 확인한다.")
    @Test
    void 당첨번호와_사용자번호_비교_정확성() {
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto w = new WinningLotto(winning, 7);

        Lotto user = new Lotto(List.of(1, 2, 3, 7, 8, 9));
        Rank rank = w.match(user);
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }
}
