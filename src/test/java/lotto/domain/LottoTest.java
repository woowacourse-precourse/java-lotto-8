package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoTest {
    @DisplayName("실패: 로또 번호 개수가 6개 초과 시")
    @Test
    void createLottoByOversize() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실패: 로또 번호 개수가 6개 미만일 시")
    @Test
    void createLottoByUndersize() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실패: 로또 번호가 1~45 범위를 벗어날 시 - 45 초과")
    @Test
    void createLottoOutOfRange1() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실패: 로또 번호가 1~45 범위를 벗어날 시 - 1 미만")
    @Test
    void createLottoOutOfRange2() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
