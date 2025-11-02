package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoMachineTest {
    private final LottoMachine lottoMachine = new LottoMachine();

    @ParameterizedTest
    @ValueSource(ints = {1500, 2100, 1001, 9999})
    void 로또_구입_금액이_1000원으로_나누어_떨어지지_않으면_예외_발생(int invalidAmount) {
        assertThatThrownBy(() -> lottoMachine.issueLottoList(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 500, -1000})
    void 로또_구입_금액이_1000원보다_작으면_예외_발생(int invalidAmount) {
        assertThatThrownBy(() -> lottoMachine.issueLottoList(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액만큼_로또를_발행() {
        int purchaseAmount = 5000;

        List<Lotto> lottoList = lottoMachine.issueLottoList(purchaseAmount);

        assertThat(lottoList).hasSize(5);
    }
}
