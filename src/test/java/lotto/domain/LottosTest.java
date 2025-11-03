package lotto.domain;

import java.util.List;
import java.util.stream.Stream;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottosTest {

    @ParameterizedTest
    @ValueSource(longs = {1000, 5000, 10000})
    void 팩토리메서드_generateRandomLottos를_통해_구매금액만큼의_랜덤_로또_리스트를_가진_인스턴스를_생성한다(long purchaseAmountInput) {
        // given
        PurchaseAmount purchaseAmount = PurchaseAmount.from(purchaseAmountInput);
        int expectedLottoCount = (int) (purchaseAmountInput / 1000);

        // when
        Lottos lottos = Lottos.generateRandomLottos(purchaseAmount);

        // then
        assertThat(lottos.getLottos().size()).isEqualTo(expectedLottoCount);
    }

    @Test
    void 팩토리메서드_from으로_인스턴스를_생성한다() {
        // given
        List<Lotto> inputLottos = Stream.of("1,2,3,4,5,6", "1,4,5,6,7,8")
                .map(Lotto::fromInput)
                .toList();

        // when
        Lottos lottos = Lottos.from(inputLottos);

        // then
        assertThat(lottos.getLottos()).hasSize(2);
    }

}