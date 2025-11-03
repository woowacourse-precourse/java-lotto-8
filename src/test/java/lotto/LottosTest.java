package lotto;

import lotto.model.Lotto;
import lotto.model.Lottos;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class LottosTest {

    @Test
    void Lottos는_Lotto를_List형태로_모아둔_1급_컬렉션이다() {
        //given
        List<Integer> list1 = new ArrayList(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> list2 = new ArrayList(List.of(1, 2, 3, 4, 5, 7));
        Lotto lotto1 = new Lotto(list1);
        Lotto lotto2 = new Lotto(list2);

        //when
        Lottos lottos = new Lottos(List.of(lotto1, lotto2));

        //then
        assertThat(lottos.getLottos().get(1)).isInstanceOf(Lotto.class);
    }
}
