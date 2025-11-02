package lotto.Model;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class LottosTest {

    @Test
    void 로또를_추가하면_저장(){
        // given
        Lottos lottos = new Lottos();
        List<Integer> numbers1 = Arrays.asList(1,2,3,4,5,6);
        List<Integer> numbers2 = Arrays.asList(7,8,9,10,11,12);

        // when
        lottos.addLotto(new Lotto(numbers1));
        lottos.addLotto(new Lotto(numbers2));

        List<Lotto> lottoGroup = lottos.getLottos();

        // then
        assertThat(lottoGroup).hasSize(2);
    }

}