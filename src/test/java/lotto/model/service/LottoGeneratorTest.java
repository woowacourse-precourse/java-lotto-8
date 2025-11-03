package lotto.model.service;

import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class LottoGeneratorTest {

    @Test
    void 구입_금액이_1000원_단위이면_해당_개수만큼_로또를_발행한다() {
        LottoGenerator generator = new LottoGenerator();
        List<Lotto> tickets = generator.generateLotto(8000);

        assertThat(tickets.size()).isEqualTo(8);
    }

    @Test
    void 구입_금액이_0이하면_예외가_발생한다() {
        LottoGenerator generator = new LottoGenerator();
        assertThatThrownBy(() -> generator.generateLotto(0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> generator.generateLotto(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외")
    void throw_when_amount_not_multiple_of_1000() {
        LottoGenerator generator = new LottoGenerator();
        assertThatThrownBy(() -> generator.generateLotto(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
