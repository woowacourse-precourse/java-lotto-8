package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class WinningLottoTest {
    @Test
    @DisplayName("정상 Lotto와 보너스 번호로 WinningLotto 생성")
    void create() {
        Lotto lotto = Lotto.of(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = WinningLotto.of(lotto, 7);

        assertThat(winningLotto).isNotNull();
    }

}