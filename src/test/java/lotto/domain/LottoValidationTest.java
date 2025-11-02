package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoValidationTest {
    @Test void size_must_be_6() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test void unique_and_in_range() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1,1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Lotto(Arrays.asList(0,2,3,4,5,6)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1,2,3,4,5,46)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}