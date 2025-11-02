package lotto.service;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoIssuerTest {

    @Test
    @DisplayName("구입 금액 8000원으로 8개의 로또를 발급한다.")
    void issueLottosCount() {
        LottoIssuer lottoIssuer = new LottoIssuer();
        long purchaseAmount = 8000L;
        List<Lotto> lottos = lottoIssuer.issueLottos(purchaseAmount);

        assertThat(lottos).hasSize(8);
    }

    @Test
    @DisplayName("발급된 로또는 6개의 유니크한 번호를 가진다.")
    void issueLottosValidation() {
        LottoIssuer lottoIssuer = new LottoIssuer();
        long purchaseAmount = 1000L;
        List<Lotto> lottos = lottoIssuer.issueLottos(purchaseAmount);

        assertThat(lottos).hasSize(1);
        assertThat(lottos.get(0).getNumbers()).hasSize(6);
        assertThat(lottos.get(0).getNumbers().stream().distinct().count()).isEqualTo(6);
    }
}
