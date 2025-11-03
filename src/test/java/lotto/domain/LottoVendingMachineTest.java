package lotto.domain;

import lotto.exception.ExceptionMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LottoVendingMachineTest {
    private LottoVendingMachine lottoVendingMachine;

    @BeforeEach
    void setUp() {
        lottoVendingMachine = new LottoVendingMachine(new LottoGenerator());
    }

    @Test
    void 로또를_구매_할_수_있다() {
        int amount = 2000;

        List<Lotto> lottos = lottoVendingMachine.buy(amount);

        assertEquals(2, lottos.size());
    }

    @Test
    void 로또_금액이_양수가_아니면_예외가_발생한다() {
        int amount = 0;

        assertThatThrownBy(() -> lottoVendingMachine.buy(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_AMOUNT_RANGE.message());
    }

    @Test
    void 로또_금액이_1000으로_나누어_떨어지지_않으면_예외가_발생한다() {
        int amount = 1500;

        assertThatThrownBy(() -> lottoVendingMachine.buy(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format(ExceptionMessage.INVALID_AMOUNT_UNIT.message(), 1000));
    }

    @Test
    void 로또_구입_수량이_10보다_크면_예외가_발생한다() {
        int amount = 15000;

        assertThatThrownBy(() -> lottoVendingMachine.buy(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format(ExceptionMessage.INVALID_QUANTITY_RANGE.message(), 10));
    }
}
