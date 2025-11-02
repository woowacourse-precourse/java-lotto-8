package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @DisplayName("구입 금액에 따라 로또를 생성한다.")
    @Test
    void 구입_금액에_따라_로또를_생성한다() {
        LottoGenerator generator = new LottoGenerator();

        LottoTickets tickets = generator.generate(8000);

        assertThat(tickets.getSize()).isEqualTo(8);
    }

    @DisplayName("생성된 로또는 6개의 번호를 가진다.")
    @Test
    void 생성된_로또는_6개의_번호를_가진다() {
        LottoGenerator generator = new LottoGenerator();

        LottoTickets tickets = generator.generate(1000);

        assertThat(tickets.getTickets().get(0).getNumbers()).hasSize(6);
    }
}