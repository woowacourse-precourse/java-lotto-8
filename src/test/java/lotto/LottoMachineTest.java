package lotto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LottoMachineTest {

    private final LottoMachine lottoMachine = new LottoMachine();

    @Test
    void 구입_금액만큼_로또가_생성된다() {
        int amountPaid = 3000;
        int quantity = amountPaid / 1000;

        Lottos lottos = lottoMachine.createLottos(amountPaid);

        assertAll(
                () -> assertNotNull(lottos),
                () -> assertEquals(quantity, lottos.getQuantity())
        );
    }

    @Test
    void 구입_금액이_단위_금액의_배수가_아닌_경우_IllegalArgumentException_발생() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> lottoMachine.createLottos(100)),
                () -> assertThrows(IllegalArgumentException.class, () -> lottoMachine.createLottos(1100))
        );
    }
}
