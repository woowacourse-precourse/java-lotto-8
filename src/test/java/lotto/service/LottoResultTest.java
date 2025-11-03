package lotto.service;

import lotto.domain.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("로또 당첨 통계를 집계한다.")
    @Test
    void 로또_당첨_통계를_집계한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 3개 일치
                new Lotto(List.of(1, 2, 3, 4, 10, 11)), // 4개 일치
                new Lotto(List.of(7, 8, 9, 10, 11, 12)) // 0개 일치
        );
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,7");
        BonusNumber bonusNumber = BonusNumber.from("6", winningNumbers);
        
        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);
        Map<Rank, Integer> statistics = result.getStatistics();
        
        assertThat(statistics.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.NONE)).isEqualTo(1);
    }

    @DisplayName("당첨 금액을 계산한다.")
    @Test
    void 당첨_금액을_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 3개 일치 - 5000원
                new Lotto(List.of(1, 2, 3, 4, 10, 11))   // 4개 일치 - 50000원
        );
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,6");
        BonusNumber bonusNumber = BonusNumber.from("7", winningNumbers);
        
        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);
        
        assertThat(result.getTotalPrize()).isEqualTo(55_000);
    }

    @DisplayName("수익률을 계산한다.")
    @Test
    void 수익률을_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)) // 3개 일치 - 5000원
        );
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,6");
        BonusNumber bonusNumber = BonusNumber.from("7", winningNumbers);
        PurchaseAmount amount = PurchaseAmount.from("8000");
        
        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);
        double profitRate = result.calculateProfitRate(amount);
        
        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("수익률을 소수점 둘째 자리에서 반올림한다.")
    @Test
    void 수익률을_소수점_둘째_자리에서_반올림한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)) // 3개 일치 - 5000원
        );
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,6");
        BonusNumber bonusNumber = BonusNumber.from("7", winningNumbers);
        PurchaseAmount amount = PurchaseAmount.from("7000");
        
        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);
        double profitRate = result.calculateProfitRate(amount);
        
        assertThat(profitRate).isEqualTo(71.4);
    }
}

