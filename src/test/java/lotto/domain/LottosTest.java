package lotto.domain;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

public class LottosTest {

    @Test
    void 로또_리스트_개수를_반환한다() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 12));

        Lottos lottos = new Lottos(List.of(lotto1, lotto2));

        assertThat(lottos.count()).isEqualTo(2);
    }

    @Test
    void 로또_리스트는_불변이어야_한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lottos lottos = new Lottos(List.of(lotto));

        List<Lotto> lottoList = lottos.getLottoList();

        assertThatThrownBy(() -> lottoList.add(new Lotto(List.of(7, 8, 9, 10, 11, 12))))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}