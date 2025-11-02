package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import lotto.generator.LottoGenerator;

class LottoServiceTest {

    static class DummyLottoGenerator implements LottoGenerator {
        @Override
        public Lotto generate() {
            return new Lotto(List.of(1, 2, 3, 4, 5, 6));
        }
    }

    @Test
    @DisplayName("돈에 맞춰 올바른 개수의 로또 생성")
    void purchaseLottos_shouldReturnCorrectNumberOfLottos() {
        LottoService service = new LottoService(new DummyLottoGenerator());
        Money money = new Money(3000);

        Lottos lottos = service.purchaseLottos(money);

        assertThat(lottos.getSize()).isEqualTo(3);
        lottos.getLottos().forEach(lotto ->
                assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6)
        );
    }
}