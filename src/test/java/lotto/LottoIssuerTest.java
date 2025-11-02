package lotto;

import lotto.app.LottoIssuer;
import lotto.domain.LottoBundle;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoIssuerTest {

    @DisplayName("로또 구입 금액을 입력하면 구입 금액에 해당하는 만큼 로또를 발행해야 한다.")
    @Test
    void 로또_구입_금액에_해당하는_만큼_로또를_발행한다(){
        int count = 3;
        LottoBundle issued = LottoIssuer.issue(count);
        assertThat(issued.value()).isEqualTo(3);
    }
}
