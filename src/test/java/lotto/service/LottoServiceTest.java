package lotto.service;

import java.util.List;
import lotto.domain.Lottos;
import lotto.strategy.FixedNumberGenerator;
import lotto.strategy.NumberGenerator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoServiceTest {

    private LottoService lottoService;

    @BeforeEach
    void setUp() {
        NumberGenerator generator = new FixedNumberGenerator();
        LottoService lottoService = new LottoService(generator);
    }

    @DisplayName("1000원을 내면 하나의 로또를 구매한다.")
    @Test
    void purchase_oneLotto() {
        Lottos lottos = lottoService.purchaseLottos(1000);

        Assertions.assertThat(lottos.size()).isEqualTo(1);
        Assertions.assertThat(lottos.toDto().getFirst().numbers()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @DisplayName("10000원을 내면 열개의 로또를 구매한다.")
    @Test
    void purchase_tenLottos() {
        Lottos lottos = lottoService.purchaseLottos(10000);

        Assertions.assertThat(lottos.size()).isEqualTo(10);
    }
}
