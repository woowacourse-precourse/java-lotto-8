package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class WinningResultTest {
    @Test
    void 초기_당첨_개수는_모두_0이다() {
        WinningResult result = new WinningResult();
        
        assertThat(result.getCount(WinningGrade.FIRST)).isEqualTo(0);
        assertThat(result.getCount(WinningGrade.SECOND)).isEqualTo(0);
        assertThat(result.getCount(WinningGrade.THIRD)).isEqualTo(0);
        assertThat(result.getCount(WinningGrade.FOURTH)).isEqualTo(0);
        assertThat(result.getCount(WinningGrade.FIFTH)).isEqualTo(0);
    }

    @Test
    void 당첨을_추가하면_개수가_증가한다() {
        WinningResult result = new WinningResult();
        
        result.addWinning(WinningGrade.FIFTH);
        result.addWinning(WinningGrade.FIFTH);
        result.addWinning(WinningGrade.FOURTH);
        
        assertThat(result.getCount(WinningGrade.FIFTH)).isEqualTo(2);
        assertThat(result.getCount(WinningGrade.FOURTH)).isEqualTo(1);
        assertThat(result.getCount(WinningGrade.THIRD)).isEqualTo(0);
    }

    @Test
    void 총_당첨_금액을_올바르게_계산한다() {
        WinningResult result = new WinningResult();
        
        result.addWinning(WinningGrade.FIFTH);
        result.addWinning(WinningGrade.FIFTH);
        result.addWinning(WinningGrade.FOURTH);
        
        long expectedTotal = 5_000 + 5_000 + 50_000;
        assertThat(result.calculateTotalPrize()).isEqualTo(expectedTotal);
    }

    @Test
    void NONE_등급은_추가되지_않는다() {
        WinningResult result = new WinningResult();
        
        result.addWinning(WinningGrade.NONE);
        result.addWinning(WinningGrade.NONE);
        
        assertThat(result.getCount(WinningGrade.FIRST)).isEqualTo(0);
        assertThat(result.calculateTotalPrize()).isEqualTo(0);
    }
}
