package lotto.domain;

import static org.assertj.core.api.Assertions.*;
import java.util.List;

import lotto.Lotto;
import org.junit.jupiter.api.Test;

class LottoTest {
    @Test
    void 여섯개가_아니면_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    void 범위_위반_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(0,2,3,4,5,6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 중복_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(1,1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 정렬_보장() {
        Lotto l = new Lotto(List.of(45,1,3,22,14,5));
        assertThat(l.getNumbers()).containsExactly(1,3,5,14,22,45);
    }
}
