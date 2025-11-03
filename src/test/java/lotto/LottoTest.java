package lotto;

import java.util.Set;
import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    @DisplayName("로또 번호가 6개를 넘으면 예외가 발생한다.")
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

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성

    @Test
    @DisplayName("로또는 주어진 Set과의 일치하는 개수를 계산한다.")
    void 로또_번호와_주어진_Set_일치_개수_계산(){
        Lotto lotto = new Lotto(List.of(1, 3, 5, 7, 9, 11));
        int same = lotto.countSameNumbers(Set.of(5,9,1,12,13,14));
        assertThat(same).isEqualTo(3);
    }

    @Test
    @DisplayName("로또 번호에 보너스 번호가 포함됐는지 확인한다.")
    void 로또_번호에_보너스_번호가_포함되어있다(){
        Lotto lotto = new Lotto(List.of(1, 3, 5, 7, 9, 11));
        assertThat(lotto.isBonusNumberContains(3)).isTrue();
    }

    @Test
    @DisplayName("로또 번호에 보너스 번호가 포함됐는지 확인한다.")
    void 로또_번호에_보너스_번호가_포함되어있지_않다(){
        Lotto lotto = new Lotto(List.of(1, 3, 5, 7, 9, 11));
        assertThat(lotto.isBonusNumberContains(4)).isFalse();
    }
}
