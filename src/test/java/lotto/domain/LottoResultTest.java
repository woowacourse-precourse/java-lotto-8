package lotto.domain;

import static lotto.global.ValidateMessage.INVALID_WINNING_NUMBER_EMPTY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultTest {

    @Test
    @DisplayName("LottoResult 생성 시 당첨 맵과 수익률을 올바르게 반환해야 한다.")
    void createLottoResult_Success() {
        // given
        Map<Rank, Integer> winningCounts = new EnumMap<>(Rank.class);
        winningCounts.put(Rank.FIFTH, 1);
        double returnRate = 50.5;

        // when
        LottoResult lottoResult = new LottoResult(winningCounts, returnRate);

        // then
        assertThat(lottoResult.winningCounts()).isEqualTo(winningCounts);
        assertThat(lottoResult.totalReturnRate()).isEqualTo(returnRate);
    }

    @Test
    @DisplayName("LottoResult 생성 시 당첨 맵이 null이면 예외가 발생해야 한다.")
    void createLottoResult_NullMap_ThrowsException() {
        // given
        double returnRate = 0.0;

        // expect
        assertThatThrownBy(() -> new LottoResult(null, returnRate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_WINNING_NUMBER_EMPTY.toString());
    }

}