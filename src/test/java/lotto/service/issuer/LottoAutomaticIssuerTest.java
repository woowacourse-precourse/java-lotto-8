package lotto.service.issuer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import lotto.domain.Lotto;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class LottoAutomaticIssuerTest {

    private final LottoNumberGenerator generator = new LottoNumberGenerator();
    private final int PRICE_PER_LOTTO = 1_000;

    @Test
    void issue_발급되는_로또개수는_제공된_금액_나누기_1000의_몫이다() {
        //given
        int testMoney = 10_000;
        LottoIssuer issuer = new LottoAutomaticIssuer(generator);
        int expected = testMoney / PRICE_PER_LOTTO;

        //when
        List<Lotto> issuedLottos = issuer.issue(testMoney);

        //then
        assertDoesNotThrow(
                () -> {
                    issuer.issue(testMoney);
                }
        );
        Assertions.assertThat(issuedLottos).hasSize(expected);
    }
}