package lotto.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class LottoStoreTest {

    LottoStore lottoStore;

    @BeforeEach
    void setUp() {
        lottoStore = new LottoStore();
    }

    @Test
    void 금액입력시_해당개수만큼_로또생성() {
        int money = 5000;
        List<Lotto> result = lottoStore.buyLottos(money);
        assertThat(result).hasSize(5);
    }

    @Test
    void 로또한장당_번호는_6개이다() {
        int money = 1000;
        List<Lotto> result = lottoStore.buyLottos(money);
        assertThat(result.getFirst().getNumbers()).hasSize(6);
    }

    @Test
    void 로또번호는_1부터45사이값이다() {
        int money = 1000;
        List<Lotto> result = lottoStore.buyLottos(money);
        for (int num : result.getFirst().getNumbers()) {
            assertThat(num).isBetween(1, 45);
        }
    }

    @Test
    void 로또번호는_중복되지않는다() {
        int money = 1000;
        List<Lotto> result = lottoStore.buyLottos(money);
        List<Integer> numbers = result.getFirst().getNumbers();
        Set<Integer> unique = new HashSet<>(numbers);
        assertThat(unique).hasSize(6);
    }

    @Test
    void 로또번호는_오름차순으로정렬된다() {
        int money = 1000;
        List<Lotto> result = lottoStore.buyLottos(money);
        List<Integer> numbers = result.getFirst().getNumbers();
        List<Integer> sorted = numbers.stream().sorted().toList();
        assertThat(numbers).isEqualTo(sorted);
    }

    @Test
    void 금액이1000원이하면_로또가발행되지않는다() {
        int money = 999;
        List<Lotto> result = lottoStore.buyLottos(money);
        assertThat(result).isEmpty();
    }

    @Test
    void 금액이0원이면_빈리스트반환() {
        int money = 0;
        List<Lotto> result = lottoStore.buyLottos(money);
        assertThat(result).isEmpty();
    }
}
