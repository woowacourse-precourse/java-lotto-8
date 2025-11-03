package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottosTest {
    @DisplayName("여러 장의 로또에 대해 일치하는 번호 개수를 비교하여 등수를 반환한다.")
    @Test
    void 여러_장의_로또_등수_비교_테스트() {
        // given
        Lotto userLotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto userLotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 45));
        Lottos lottos = new Lottos(List.of(userLotto1, userLotto2));

        Lotto main = new Lotto(List.of(1, 2, 3, 4, 15, 16));
        WinningNumbers winning = new WinningNumbers(main, 45);

        // when
        List<Rank> results = lottos.compareLottos(winning);

        // then
        assertThat(results).containsExactly(Rank.FOURTH, Rank.NONE);
    }

    @DisplayName("메인 번호 5개 + 보너스 번호 일치 시 2등을 반환하고, 메인 번호 5개만 일치하면 3등을 반환한다.")
    @Test
    void 보너스_번호_일치_테스트() {
        // given
        Lotto userLotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 45));
        Lotto userLotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lottos lottos = new Lottos(List.of(userLotto1, userLotto2));

        Lotto main = new Lotto(List.of(1, 2, 3, 4, 5, 16));
        WinningNumbers winning = new WinningNumbers(main, 45);

        // when
        List<Rank> results = lottos.compareLottos(winning);

        // then
        assertThat(results).containsExactly(Rank.SECOND, Rank.THIRD);
    }

    @DisplayName("로또가 1장도 없으면 예외가 발생한다.")
    @Test
    void 로또_빈_리스트_예외_테스트() {
        assertThatThrownBy(() -> new Lottos(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
