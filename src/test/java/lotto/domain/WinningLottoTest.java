package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {
    private static final List<Integer> LOTTO_NUMBERS_VALID = List.of(1,
            2,
            3,
            4,
            5,
            6);
    private static final int BONUS_NUMBER_DUPLICATED_WITH_LOTTO_NUMBER = 6;
    private static final int BONUS_NUMBER_NOT_DUPLICATED_WITH_LOTTO_NUMBER = 7;

    @Test
    @DisplayName("로또 번호와 보너스 번호가 중복되면 예외가 발생한다.")
    void lottoNumberAndBonusNumber_duplicated_throwsException() {
        // Given
        Lotto lotto = new Lotto(LOTTO_NUMBERS_VALID);
        BonusNumber duplicatedBonusNumber = new BonusNumber(
                BONUS_NUMBER_DUPLICATED_WITH_LOTTO_NUMBER);
        // When / Then
        assertThatThrownBy(() -> new WinningLotto(lotto, duplicatedBonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호와 보너스 번호가 중복되지 않아야 한다.")
    void lottoNumberAndBonusNumber_notDuplicated_isValid() {
        // Given
        WinningLotto winningLotto =
                new WinningLotto(
                        new Lotto(LOTTO_NUMBERS_VALID),
                        new BonusNumber(
                                BONUS_NUMBER_NOT_DUPLICATED_WITH_LOTTO_NUMBER));
        // When / Then
        assertThat(winningLotto.getLotto().getNumbers())
                .doesNotContain(winningLotto.getBonusNumber().getNumber());
    }
}
