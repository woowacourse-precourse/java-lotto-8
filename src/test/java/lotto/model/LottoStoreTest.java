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
    void 로또번호크기_정상처리() {
        int money = 1000;
        List<Lotto> result = lottoStore.buyLottos(money);
        assertThat(result.getFirst().getNumbers()).hasSize(6);
    }

    @Test
    void 로또번호범위처리() {
        int money = 1000;
        List<Lotto> result = lottoStore.buyLottos(money);
        for (int num : result.getFirst().getNumbers()) {
            assertThat(num).isBetween(1, 45);
        }
    }

    @Test
    void 로또번호_중복처리() {
        int money = 1000;
        List<Lotto> result = lottoStore.buyLottos(money);
        List<Integer> numbers = result.getFirst().getNumbers();
        Set<Integer> unique = new HashSet<>(numbers);
        assertThat(unique).hasSize(6);
    }

    @Test
    void 로또번호_정렬처리() {
        int money = 1000;
        List<Lotto> result = lottoStore.buyLottos(money);
        List<Integer> numbers = result.getFirst().getNumbers();
        List<Integer> sorted = numbers.stream().sorted().toList();
        assertThat(numbers).isEqualTo(sorted);
    }

    @Test
    void 로또_금액단위_처리() {
        int money = 999;
        List<Lotto> result = lottoStore.buyLottos(money);
        assertThat(result).isEmpty();
    }
}
