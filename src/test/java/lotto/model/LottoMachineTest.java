package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoMachineTest {
    private final LottoMachine lottoMachine = new LottoMachine();

    @Test
    void issueLottos() {
        List<Lotto> lottos = lottoMachine.issue(5000);
        assertThat(lottos).hasSize(5);
    }

    @ParameterizedTest
    @ValueSource(ints = {1500, 2200, 3333})
    void issueByInvalidAmount(int amount) {
        assertThatThrownBy(() -> lottoMachine.issue(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @Test
    void issueByTooSmallAmount() {
        assertThatThrownBy(() -> lottoMachine.issue(-1000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
    }

    @Test
    void issuedLottoHasSixNumbers() {
        List<Lotto> lottos = lottoMachine.issue(1000);
        assertThat(lottos.get(0).getNumbers()).hasSize(6);
    }
}
