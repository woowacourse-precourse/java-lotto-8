package lotto.application.service;

import lotto.application.port.inbound.WinningLottoUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.WinningLottoRow;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinningLottoServiceTest {
    private static final List<Integer> FIXED_NUMBERS = List.of(1, 2, 3, 4, 5, 6);
    private static final int BONUS_NUMBER = 7;
    private final WinningLottoUseCase winningLottoUseCase = new WinningLottoService();

    @Test
    @DisplayName("당첨 번호 반환 테스트")
    void 당첨_로또_반환_테스트() {
        // give && when
        WinningLottoRow winningLottoRow = winningLottoUseCase.validateBonusAndCompose(new LottoRow(FIXED_NUMBERS), BONUS_NUMBER);

        // then
        assertThat(winningLottoRow.numbers()).isEqualTo(FIXED_NUMBERS);
        assertThat(winningLottoRow.bonusNumber()).isEqualTo(BONUS_NUMBER);


    }
}
