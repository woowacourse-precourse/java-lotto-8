package lotto.lottfactory;

import lotto.domain.factory.LottoFactory;
import lotto.domain.lotto.Lotto;
import lotto.domain.ticket.LottoTicket;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoFactoryTest {

    private final LottoFactory lottoFactory = new LottoFactory();

    @Test
    @DisplayName("로또 티켓 금액이 8000원일 경우 8개의 로또가 생성된다")
    void generateLotto_TicketCount() {
        LottoTicket lottoTicket = new LottoTicket(8000);
        List<Lotto> lottos = lottoFactory.generateLotto(lottoTicket);

        assertThat(lottos).hasSize(8);
    }

    @Test
    @DisplayName("각 로또 번호는 6개의 중복되지 않은 숫자로 구성된다")
    void generateLotto_NumberCountAndUnique() {
        LottoTicket lottoTicket = new LottoTicket(1000);
        List<Lotto> lottos = lottoFactory.generateLotto(lottoTicket);

        for (Lotto lotto : lottos) {
            List<Integer> numbers = lotto.getNumbers();
            assertThat(numbers).hasSize(6);
            assertThat(numbers).doesNotHaveDuplicates();
        }
    }

    @Test
    @DisplayName("로또 번호는 1부터 45 사이의 숫자만 포함한다")
    void generateLotto_NumberRange() {
        LottoTicket lottoTicket = new LottoTicket(1000);
        List<Lotto> lottos = lottoFactory.generateLotto(lottoTicket);

        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers())
                    .allMatch(num -> num >= 1 && num <= 45);
        }
    }

    @Test
    @DisplayName("로또 번호는 오름차순으로 정렬되어야 한다")
    void generateLotto_NumbersSorted() {
        LottoTicket lottoTicket = new LottoTicket(1000);
        List<Lotto> lottos = lottoFactory.generateLotto(lottoTicket);

        for (Lotto lotto : lottos) {
            List<Integer> numbers = lotto.getNumbers();
            List<Integer> sorted = numbers.stream().sorted().toList();
            assertThat(numbers).isEqualTo(sorted);
        }
    }

    @Test
    @DisplayName("generateWinningLotto는 입력한 번호 그대로 로또를 생성한다")
    void generateWinningLotto_ReturnsSameNumbers() {
        List<Integer> inputNumbers = List.of(1, 2, 3, 4, 5, 6);
        Lotto winningLotto = lottoFactory.generateWinningLotto(inputNumbers);

        assertThat(winningLotto.getNumbers()).containsExactlyElementsOf(inputNumbers);
    }
}
