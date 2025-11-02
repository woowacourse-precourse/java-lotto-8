package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @DisplayName("로또 번호의 개수가 6개 넘어가면 예외 발생한다")
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 중복된 번호가 있습니다.");
    }

    @DisplayName("로또 번호는 1~45 사이")
    @Test
    void 로또_번호가_1에서45_사이가_아니면_예외_발생한다(){
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 55,34)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1~45 사이여야 합니다.");


    }

    @DisplayName("구매한 로또 번호가 당첨 번호와 비교 후 5개 일치하고 보너스 번호와 불일치할 때 3등 상금과 일치한다")
    @Test
    void 구매한_로또번호와_당첨번호_비교후_로또_등수_더한다_5개_일치_보너스_불일치(){
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(List.of(4,5,6,3,2,9),15);
        //int matchCount = lotto.match(winningLotto);
        //int rankNum = winningLotto.rank(matchCount);
        Rank result =winningLotto.match(lotto);//....?
        assertThat(result).isEqualTo(Rank.THIRD);
    }

}
