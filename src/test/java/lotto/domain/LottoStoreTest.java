package lotto.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import net.bytebuddy.asm.Advice.Thrown;
import org.junit.jupiter.api.Test;

public class LottoStoreTest {

    @Test
    void 금액이_천원_단위가_아니면_예외가_발생한다() {
        LottoStore s = new LottoStore(new NumberGenerator());
        assertThatThrownBy(() -> s.buy(1100))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 금액이_음수_혹은_0이면_예외가_발생한다() {
        LottoStore s = new LottoStore(new NumberGenerator());
        assertThatThrownBy(() -> s.buy(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> s.buy(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 금액만큼_로또를_산다() {
        LottoStore s = new LottoStore(new NumberGenerator());
        List<Lotto> tickets = s.buy(8000);
        assertThat(tickets).hasSize(8);
    }
}
