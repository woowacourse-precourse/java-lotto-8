package lotto.controller;

import lotto.model.WinnerNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
public class WinnerNumberTest {

    @DisplayName("보너스 넘버가, 당첨 번호에 중복되면 오류가 발생한다.")
    @Test
    void duplicateTest() {
        assertThatThrownBy(() -> new WinnerNumber(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
