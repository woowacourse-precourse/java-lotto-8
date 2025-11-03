package lotto.domain.generator;

import lotto.domain.model.Lotto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @Test
    void generateNumbers_6개_중복없는_번호_반환() {
        List<Integer> numbers = LottoGenerator.generateNumbers();

        assertThat(numbers).hasSize(6);
        assertThat(numbers).doesNotHaveDuplicates();
        assertThat(numbers).allMatch(n -> n >= 1 && n <= 45);
    }

    @Test
    void generateTickets_요청한_개수만큼_로또_생성() {
        List<Lotto> tickets = LottoGenerator.generateTickets(5);

        assertThat(tickets).hasSize(5);
        assertThat(tickets)
                .allSatisfy(lotto -> assertThat(lotto.getNumbers()).hasSize(6));
    }
}
