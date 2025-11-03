package lotto.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import java.util.List;

class LottoFactoryTest {

    @Test
    void 랜덤_로또_한장_생성시_6개의_고유번호를_포함한다() {
        LottoFactory factory = new LottoFactory();
        Lotto lotto = factory.createRandomLotto();
        List<Integer> nums = lotto.getNumbers();

        assertThat(nums).hasSize(6);
        assertThat(nums).doesNotHaveDuplicates();
        assertThat(nums).allMatch(n -> n >= 1 && n <= 45);
    }

    @Test
    void 여러장의_로또를_생성할_수_있다() {
        LottoFactory factory = new LottoFactory();
        List<Lotto> lottos = factory.createMultipleLottos(5);
        assertThat(lottos).hasSize(5);
    }
}
