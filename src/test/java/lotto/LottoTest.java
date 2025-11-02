package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 로또 구매 단위 테스트
    @Test
    @DisplayName("구입 금액만큼 로또를 발행한다")
    void purchaseLottoCountTest() {
        // given
        LottoMachine lottoMachine = new LottoMachine();
        int purchasePrice = 6000;

        // when
        List<Lotto> purchasedLottos = lottoMachine.purchaseLotto(purchasePrice);

        // then
        assertThat(purchasedLottos.size()).isEqualTo(6);
    }

    @Test
    @DisplayName("로또 번호의 개수가 6개가 아니면 IllegalArgumentException을 발생시킨다.")
    void createLottoByInvalidSize() {
        // 7개일 때
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");

        // 5개일 때
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");
    }


    // --- 당첨 번호 테스트 ---

    @Test
    @DisplayName("[예외] 당첨 번호에 숫자가 아닌 값이 포함되면 예외가 발생한다")
    void winningNumbersWithNonNumeric() {
        assertThatThrownBy(() -> Validator.validateNumbers("1,2,3,a,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("[예외] 당첨 번호가 6개가 아니면 예외가 발생한다")
    void winningNumbersInvalidSize() {
        assertThatThrownBy(() -> Validator.validateNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    @Test
    @DisplayName("[예외] 당첨 번호에 중복이 있으면 예외가 발생한다")
    void winningNumbersWithDuplicates() {
        assertThatThrownBy(() -> Validator.validateNumbers("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 중복될 수 없습니다.");
    }

    @Test
    @DisplayName("[예외] 당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    void winningNumbersOutOfRange() {
        assertThatThrownBy(() -> Validator.validateNumbers("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }


    // --- 보너스 번호 테스트 ---

    @Test
    @DisplayName("올바른 보너스 번호는 int를 반환한다")
    void validBonusNumber() {
        assertThat(Validator.validateNumber("45")).isEqualTo(45);
        assertThat(Validator.validateNumber("1")).isEqualTo(1);
    }

    @Test
    @DisplayName("[예외] 보너스 번호가 1 미만이면 예외가 발생한다")
    void bonusNumberOutOfRangeLow() {
        assertThatThrownBy(() -> Validator.validateNumber("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    @DisplayName("[예외] 보너스 번호가 45 초과면 예외가 발생한다")
    void bonusNumberOutOfRangeHigh() {
        assertThatThrownBy(() -> Validator.validateNumber("46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    @DisplayName("[예외] 보너스 번호가 숫자가 아니면 예외가 발생한다")
    void bonusNumberNonNumeric() {
        assertThatThrownBy(() -> Validator.validateNumber("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 숫자여야 합니다.");
    }


    // --- 당첨 결과 관련 테스트 ---
    @Test
    @DisplayName("두 로또 간의 일치하는 번호 개수를 반환한다")
    void countMatchingNumbers() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(4, 5, 6, 7, 8, 9));

        // when
        int matchCount = lotto1.countMatchingNumbers(lotto2);

        // then
        assertThat(matchCount).isEqualTo(3);
    }

    @Test
    @DisplayName("로또가 특정 번호를 포함하는지 확인한다 (true)")
    void containsNumber_True() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(lotto.containsNumber(5)).isTrue();
    }

    @Test
    @DisplayName("로또가 특정 번호를 포함하지 않는지 확인한다 (false)")
    void containsNumber_False() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(lotto.containsNumber(10)).isFalse();
    }


    // --- 수익률 관련 테스트 ---
    @Test
    @DisplayName("등수별 당첨 개수를 정확히 집계한다")
    void calculateRankCounts() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Lotto> purchasedLottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 5등
                new Lotto(List.of(1, 2, 3, 4, 10, 11)), // 4등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),  // 3등
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // 꽝
        );

        // when
        LottoStatistics statistics = new LottoStatistics(purchasedLottos, winningLotto);
        Map<Rank, Integer> rankCounts = statistics.getRankCounts();

        // then
        assertThat(rankCounts.get(Rank.FIRST)).isEqualTo(0);
        assertThat(rankCounts.get(Rank.SECOND)).isEqualTo(0);
        assertThat(rankCounts.get(Rank.THIRD)).isEqualTo(1);
        assertThat(rankCounts.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(rankCounts.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(rankCounts.get(Rank.NONE)).isEqualTo(1);
    }

    @Test
    @DisplayName("총 수익률을 정확히 계산한다")
    void calculateProfitRate_Example() {
        // given: 8000원 구매, 5등 1개 당첨
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Lotto> purchasedLottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 5등
                new Lotto(List.of(8, 9, 10, 11, 12, 13)), // 꽝
                new Lotto(List.of(14, 15, 16, 17, 18, 19)), // 꽝
                new Lotto(List.of(20, 21, 22, 23, 24, 25)), // 꽝
                new Lotto(List.of(26, 27, 28, 29, 30, 31)), // 꽝
                new Lotto(List.of(32, 33, 34, 35, 36, 37)), // 꽝
                new Lotto(List.of(38, 39, 40, 41, 42, 43)), // 꽝
                new Lotto(List.of(44, 45, 1, 8, 9, 10))  // 꽝
        );

        // when
        LottoStatistics statistics = new LottoStatistics(purchasedLottos, winningLotto);
        double profitRate = statistics.getProfitRate();

        // then
        assertThat(profitRate).isEqualTo(62.5);
    }
}
