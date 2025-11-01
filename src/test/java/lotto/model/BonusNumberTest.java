package lotto.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static lotto.model.LottoConstants.LOTTO_LAST_NUMBER;
import static lotto.model.LottoConstants.LOTTO_START_NUMBER;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class BonusNumberTest {

    private Lotto lotto;

    @BeforeEach
    void setUp() {
        lotto = new Lotto(List.of(2, 3, 4, 5, 6, 7));
    }

    @Test
    void value() {
        BonusNumber bonusNumber = BonusNumber.of(1, lotto);
        assertThat(bonusNumber.value()).isEqualTo(1);
    }

    @DisplayName("보너스 숫자가 최소값 최대값 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 46})
    void 보너스_숫자_최소값_최대값_테스트(int number) {
        assertThatThrownBy(() -> BonusNumber.of(number, lotto))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 숫자가 로또 당첨번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_숫자_중복_테스트() {
        assertThatThrownBy(() -> BonusNumber.of(3, lotto))
                .isInstanceOf(IllegalArgumentException.class);
    }
}