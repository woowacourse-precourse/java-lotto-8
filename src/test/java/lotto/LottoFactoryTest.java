package lotto;

import lotto.domain.Lotto;
import lotto.factory.AutoLottoFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoFactoryTest {
    @Test
    @DisplayName("요청한 개수에 맞게 로또를 출력한다 / 개별 로또 검증은 LottoTest에서...")
    void 로또를_생성한다() {
        AutoLottoFactory autoLottoFactory = new AutoLottoFactory();
        List<Lotto> lotto = autoLottoFactory.printLotto(4);

        assertThat(lotto).hasSize(4);
    }
}
