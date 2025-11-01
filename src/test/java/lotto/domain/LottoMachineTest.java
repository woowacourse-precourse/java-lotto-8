package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class LottoMachineTest {
    @DisplayName("발행 수량이 1 미만이면 예외가 발생한다")
    @Test
    void throwExceptionWhenQuantityBelowOne() {
        LottoMachine lottoMachine = new LottoMachine();

        assertThatIllegalArgumentException()
                .isThrownBy(() -> lottoMachine.purchase(0))
                .withMessage("[ERROR] 발행할 로또 수량은 1개 이상이어야 합니다.");
    }
}
