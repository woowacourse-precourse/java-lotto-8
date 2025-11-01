package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.domain.aggregate.PurchasedLottos;
import lotto.domain.entity.Lotto;
import lotto.port.NumberGenerator;
import org.junit.jupiter.api.Test;

class PurchasedLottosTest {

    @Test
    void N개의_로또를_생성하면_크기가_N이다() {
        NumberGenerator stub = () -> List.of(1, 2, 3, 4, 5, 6);

        PurchasedLottos purchased = createPurchasedLottos(3, stub);

        assertThat(purchased.size()).isEqualTo(3);
    }

    @Test
    void 생성_중_실패하면_예외() {
        NumberGenerator stub = createGeneratorWithSecondInvalid();

        assertThatThrownBy(() -> createPurchasedLottos(3, stub))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_목록은_불변이다() {
        NumberGenerator stub = () -> List.of(1, 2, 3, 4, 5, 6);

        PurchasedLottos purchased = createPurchasedLottos(1, stub);

        assertThatThrownBy(() -> purchased.getLottos().add(purchased.getLottos().get(0)))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    private NumberGenerator createGeneratorWithSecondInvalid() {
        AtomicInteger count = new AtomicInteger();
        return () -> {
            if (count.incrementAndGet() == 2) {
                return List.of(1, 2, 3, 4, 5, 5);
            }
            return List.of(1, 2, 3, 4, 5, 6);
        };
    }

    private PurchasedLottos createPurchasedLottos(int count, NumberGenerator generator) {
        List<Lotto> created = IntStream.range(0, count)
                .mapToObj(i -> new Lotto(generator.generate()))
                .collect(Collectors.toList());
        return new PurchasedLottos(created);
    }
}
