package lotto.domain;

import lotto.constant.LottoMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class WinningLottoTest {
    @Test
    @DisplayName("정상 Lotto와 보너스 번호로 WinningLotto 생성")
    void create() {
        Lotto lotto = Lotto.of(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = WinningLotto.of(lotto, 7);

        assertThat(winningLotto).isNotNull();
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    void duplicateBonus() {
        Lotto lotto = Lotto.of(List.of(1,2,3,4,5,6));

        assertThatThrownBy(() -> WinningLotto.of(lotto, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoMessages.duplicateBonusNumberError());
    }
}