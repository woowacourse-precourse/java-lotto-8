package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import lotto.model.Lotto;
import org.junit.jupiter.api.Test;

class LottoFactoryTest {

    @Test
    void 지정_개수만큼_로또_생성() {
        LottoFactory factory = new LottoFactory();
        List<Lotto> lottos = factory.createLottos(5);
        assertThat(lottos).hasSize(5);
    }

    @Test
    void 로또_번호_개수_중복_정렬_테스트() {
        LottoFactory factory = new LottoFactory();
        List<Lotto> lottos = factory.createLottos(3);

        for (Lotto lotto : lottos) {
            List<Integer> nums = lotto.getNumbers();
            assertThat(nums).hasSize(6);
            assertThat(new HashSet<>(nums).size()).isEqualTo(6);
            for (int i = 0; i < nums.size() - 1; i++) {
                assertThat(nums.get(i)).isLessThan(nums.get(i + 1));
            }
        }
    }
}