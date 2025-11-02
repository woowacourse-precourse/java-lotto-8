package lotto.domain;

import static lotto.global.ValidateMessage.INVALID_DUPLICATE_BONUS_NUMBER;
import static lotto.global.ValidateMessage.INVALID_NOT_NULL;
import static lotto.global.ValidateMessage.INVALID_NUMBER_RANGE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {

    @DisplayName("로또 당첨 번호가 null이면 예외가 발생한다.")
    @Test
    void validateNotNull() throws Exception {

        // expect
        assertThatThrownBy(()-> WinningLotto.of(null, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_NOT_NULL.toString());
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void validateBonusNumberRange() throws Exception {
        //given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // expect
        assertThatThrownBy(()-> WinningLotto.of(lotto, -7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_NUMBER_RANGE.toString());
    }

    @DisplayName("보너스 번호가 로또 번호와 중복이면 예외가 발생한다.")
    @Test
    void validateBonusNumberDuplicateOfLottoNumber() throws Exception {
        //given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // expect
        assertThatThrownBy(()-> WinningLotto.of(lotto, 4))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_DUPLICATE_BONUS_NUMBER.toString());
    }

    @DisplayName("당첨 번호을 생성 할 수 있다.")
    @Test
    void create() throws Exception {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        WinningLotto result = WinningLotto.of(lotto, 7);

        // then
        assertThat(result).isNotNull();
    }

 }