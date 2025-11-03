package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {

    LottoService lottoService = new LottoService();

    @Test
    @DisplayName("자동 로또 번호가 요청한 개수만큼 생성되는지 확인")
    void generateAutoLottoNumbers_shouldGenerateCorrectCount() {
        // given
        int ticketCount = 5;

        // when
        List<Lotto> lottos = lottoService.generateAutoLottoNumbers(ticketCount);

        // then
        assertThat(lottos).hasSize(ticketCount);
        assertThat(lottos.get(0).getNumbers()).hasSize(6);
    }

    @Test
    @DisplayName("로또 번호와 당첨 번호를 비교하여 올바른 순위를 반환하는지 확인")
    void matchNumbers_shouldReturnCorrectRank() {
        // given
        Lotto myLotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
        Lotto winningNumbers = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 7));
        int bonusNumber = 6;

        // when
        LottoRank rank = lottoService.matchNumbers(myLotto, winningNumbers, bonusNumber);

        // then
        assertThat(rank).isEqualTo(LottoRank.SECOND);
    }

    @Test
    @DisplayName("복수의 로또 결과를 종합하여 결과 Map을 올바르게 계산하는지 확인")
    void calculateResult_shouldCountEachRankCorrectly() {
        // given
        Lotto winningNumbers = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        List<Lotto> purchased = List.of(
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6)),
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 7)),
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 8)),
                new Lotto(Arrays.asList(1, 2, 3, 4, 8, 9))
        );

        // when
        Map<LottoRank, Integer> result = lottoService.calculateResult(purchased, winningNumbers, bonusNumber);

        // then
        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(result.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(result.get(LottoRank.THIRD)).isEqualTo(1);
    }

    @Test
    @DisplayName("수익률을 소수점 둘째 자리에서 반올림하여 계산하는지 확인")
    void calculateProfitRatio_shouldReturnCorrectRoundedValue() {
        // given
        Map<LottoRank, Integer> result = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            result.put(rank, 0);
        }
        result.put(LottoRank.FIRST, 1);

        int totalPurchaseAmount = 2000;

        // when
        double profitRatio = lottoService.calculateProfitRatio(result, totalPurchaseAmount);

        // then
        assertThat(profitRatio).isEqualTo(100000000.0);
    }
}
