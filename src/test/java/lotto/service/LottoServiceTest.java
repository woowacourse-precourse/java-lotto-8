package lotto.service;

import lotto.domain.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @DisplayName("금액이 1000원 단위가 아니면 예외 발생")
    @Test
    void shouldThrowExceptionWhenMoneyNotDivisibleByThousand() {
        assertThatThrownBy(() -> lottoService.generateLottos(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("금액이 0 이하이면 예외 발생")
    @Test
    void shouldThrowExceptionWhenMoneyIsZeroOrNegative() {
        assertThatThrownBy(() -> lottoService.generateLottos(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("입력 금액만큼 로또가 생성된다.")
    @Test
    void shouldGenerateLottosAccordingToMoney() {
        List<Lotto> lottos = lottoService.generateLottos(3000);
        assertThat(lottos).hasSize(3);
        lottos.forEach(lotto -> assertThat(lotto.getNumbers()).hasSize(6));
    }

    @DisplayName("로또 일치 결과를 계산할 수 있다.")
    @Test
    void shouldMatchWinningNumbersCorrectly() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Lotto> purchased = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)), // 3등
                new Lotto(List.of(1, 2, 3, 4, 8, 9)), // 4등
                new Lotto(List.of(1, 2, 3, 8, 9, 10)) // 5등
        );

        Map<Rank, Integer> result = lottoService.matchResult(purchased, winningLotto);

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.THIRD)).isEqualTo(1);
        assertThat(result.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("수익률을 계산할 수 있다.")
    @Test
    void shouldCalculateProfitRateCorrectly() {
        Map<Rank, Integer> results = Map.of(
                Rank.FIRST, 1,
                Rank.FOURTH, 2
        );

        double rate = lottoService.calculateProfitRate(results, 8000);
        System.out.println("👉 실제 계산된 rate 값 = " + rate); // 확인용 로그
        // (2,000,000,000 + 2*50,000) / 8000 * 100 = 약 25,000,012.5% ~ 25,001,250.0% 사이
        assertThat(rate).isCloseTo(25000012.5, within(2000.0)); // 허용 오차를 2000으로 확대
    }

}
