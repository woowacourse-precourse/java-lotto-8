package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호가 1부터 45가 아닌 경우 예외 발생")
    @Test
    void 로또_번호가_1부터_45가_아닌_경우_예외_발생() {
        assertThatThrownBy(() -> new Lotto(List.of(46, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("로또 번호가 중복 없는 6개인 경우 정상 생성")
    @Test
    void 로또_번호가_중복_없는_6개인_경우_정상_생성() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("두 개의 로또를 비교하여 일치하는 번호의 갯수를 정상 반환")
    void 두_개의_로또를_비교하여_일치하는_번호의_갯수를_정상_반환() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        Lotto compareLotto1 = new Lotto(List.of(1, 2, 3, 7, 8, 9));
        Lotto compareLotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto compareLotto3 = new Lotto(List.of(31, 32, 33, 34, 35, 36));

        int match3 = lotto.countMatchesWith(compareLotto1);
        int match6 = lotto.countMatchesWith(compareLotto2);
        int match0 = lotto.countMatchesWith(compareLotto3);

        assertThat(match3).isEqualTo(3);
        assertThat(match6).isEqualTo(6);
        assertThat(match0).isEqualTo(0);
    }
}
