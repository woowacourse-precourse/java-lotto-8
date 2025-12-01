package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
    @DisplayName("validateNumberRange : 로또 번호의 숫자가 1~45 범위에 포함되지 않은 경우")
    @Test
    void validateLottoRangeTest(){
        //then
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 46, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 1~45 범위의 숫자여야 합니다.");
    }

    @DisplayName("validateLottoDuplicate : 로또 번호의 숫자가 중복된 경우")
    @Test
    void validateLottoDuplicateTest(){
        //then
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 3)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 서로 다른 6개 숫자여야 합니다.");
    }

    @DisplayName("countMatchTest : 당첨 번호와 발행된 로또의 당첨 번호 일치 숫자 조회")
    @Test
    void countMatchTest(){
        //given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        //when
        int count = lotto.countMatch(List.of(1, 2, 7, 4, 5, 45));
        //then
        assertThat(count).isEqualTo(4);
    }

    @DisplayName("countMatchTest : 당첨 번호와 발행된 로또의 당첨 번호 일치 숫자 조회")
    @Test
    void bonusContains(){
        //given
        Lotto lotto = new Lotto(List.of(1, 2, 28, 4, 5, 41));
        //when
        int bonus = 28;
        //then
        assertThat(lotto.bonusContains(bonus)).isEqualTo(true);
    }
}
