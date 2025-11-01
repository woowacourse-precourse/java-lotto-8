package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class WinningNumbersTest {

    @DisplayName("기본 당첨번호 6개와 보너스번호 1개로 당첨번호를 정상생성")
    @Test
    void 기본당첨번호_6개와_보너스번호_1개로_당첨번호_정상생성() {
        Lotto baseNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        assertThatCode(() -> WinningNumbers.of(baseNumbers, bonusNumber))
                .doesNotThrowAnyException();
    }

    @DisplayName("보너스 번호가 1부터 45가 아닌 경우 예외 발생")
    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 46})
    void 보너스_번호가_1부터_45가_아닌_경우_예외_발생(int bounsNumberValue) {
        Lotto baseNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = bounsNumberValue;

        assertThatThrownBy(() -> WinningNumbers.of(baseNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 기본 당첨번호와 중복인 경우 예외발생")
    @Test
    void 보너스번호가_기본당첨번호와_중복인_경우_예외발생() {
        Lotto baseNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 6;

        assertThatThrownBy(() -> WinningNumbers.of(baseNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 기본 당첨 번호와 중복되지 않게 해주세요.");
    }

}
