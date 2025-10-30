package lotto;

import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoTest {
    @Test
    void 로또번호_정렬() {
        List<Integer> numbers = List.of(9, 1, 3, 34, 7, 6);
        Lotto lotto = new Lotto(numbers);
        assertThat(lotto.copyAndSort()).isEqualTo(List.of(1, 3, 6, 7, 9, 34));
    }
}
