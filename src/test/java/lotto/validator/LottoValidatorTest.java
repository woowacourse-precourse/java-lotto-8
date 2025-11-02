package lotto.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import java.util.List;
import java.util.ArrayList;
import lotto.domain.Lotto;

public class LottoValidatorTest {

	@DisplayName("구입 금액이 1000원 단위의 양수면 예외가 발생하지 않는다.")
    @Test
    void 구입금액이_1000원단위_양수이면_예외발생X() {
        assertThatCode(() -> LottoValidator.validateMoney(1000))
                .doesNotThrowAnyException();
        assertThatCode(() -> LottoValidator.validateMoney(8000))
                .doesNotThrowAnyException();
    }

    @DisplayName("구입 금액이 0원 이하면 예외가 발생한다.")
    @Test
    void 구입금액이_0원_이하이면_예외발생() {
        assertThatThrownBy(() -> LottoValidator.validateMoney(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoValidator.validateMoney(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입금액이_1000원단위가_아니면_예외발생() {
        assertThatThrownBy(() -> LottoValidator.validateMoney(1001))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoValidator.validateMoney(8001))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 1~45이고 당첨 번호와 중복되지 않으면 통과한다.")
    @Test
    void 보너스_번호가_1_부터_45_사이의_숫자이고_당첨_번호와_중복되지_않으면_통과() {
        assertThatCode(() ->
                LottoValidator.validateBonusNumber(7, new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6))))
        ).doesNotThrowAnyException();
    }

    @DisplayName("보너스 번호가 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 보너스_번호가_범위를_벗어나면_예외가_발생() {
        assertThatThrownBy(() ->
                LottoValidator.validateBonusNumber(0, new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6))))
        ).isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() ->
                LottoValidator.validateBonusNumber(46, new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6))))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생() {
        assertThatThrownBy(() ->
                LottoValidator.validateBonusNumber(6, new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6))))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    
}
