package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottosTest {

    @Test
    void 로또_목록을_불변으로_보관한다() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(7,8,9,10,11,12))
        ));

        assertThatThrownBy(() -> lottos.toList().add(new Lotto(List.of(1,2,3,4,5,6))))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void 로또_개수를_반환할_수_있다() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(7,8,9,10,11,12))
        ));

        assertThat(lottos.size()).isEqualTo(2);
    }
}
