package lotto.domain;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {

    @DisplayName("보너스 번호가 1~45가 아닌 걍우 예외를 발생시킨다.")
    @Test
    void validate_bonusNumberInBoundary() {
        Lotto testLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 46;

        Assertions.assertThatThrownBy(() -> new WinningLotto(testLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 로또 번호와 중복될 경우 예외를 발생시킨다.")
    @Test
    void validate_bonusNumberDuplicates() {
        Lotto testLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 6;

        Assertions.assertThatThrownBy(() -> new WinningLotto(testLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
