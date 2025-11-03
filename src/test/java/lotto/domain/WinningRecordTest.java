package lotto.domain;

import lotto.dto.MatchCount;
import lotto.enums.WinningRecordStandard;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static lotto.enums.WinningRecordStandard.*;
import static org.assertj.core.api.Assertions.assertThat;

class WinningRecordTest {

    @Test
    @DisplayName("[SUCCESS] 생성 시 모든 등수의 당첨 개수는 0으로 초기화된다")
    void constructor_initializes_all_standards_with_zero_count() {
        // given
        long purchaseAmount = 10_000L;

        // when
        WinningRecord winningRecord = new WinningRecord(purchaseAmount);

        // then
        for (WinningRecordStandard standard : WinningRecordStandard.values()) {
            assertThat(winningRecord.getCount(standard))
                    .as("초기 등수 %s 의 개수는 0이어야 한다", standard)
                    .isZero();
        }
    }

    @Test
    @DisplayName("[SUCCESS] match 호출 시 등수별 당첨 개수가 누적된다")
    void match_accumulates_counts_for_each_winning_record_standard() {
        // given
        long purchaseAmount = 10_000L;
        WinningRecord winningRecord = getWinningRecord(purchaseAmount);

        // then
        assertThat(winningRecord.getCount(THREE)).isEqualTo(2);
        assertThat(winningRecord.getCount(FOUR)).isEqualTo(1);
        assertThat(winningRecord.getCount(FIVE)).isEqualTo(1);
        assertThat(winningRecord.getCount(FIVE_WITH_BONUS)).isEqualTo(1);
        assertThat(winningRecord.getCount(SIX)).isEqualTo(1);
        assertThat(winningRecord.getCount(NO_REWARD)).isEqualTo(1);
    }

    private static WinningRecord getWinningRecord(long purchaseAmount) {
        WinningRecord winningRecord = new WinningRecord(purchaseAmount);

        List<MatchCount> matchResults = List.of(
                new MatchCount(3, false),
                new MatchCount(3, false),
                new MatchCount(4, false),
                new MatchCount(5, false),
                new MatchCount(5, true),
                new MatchCount(6, false),
                new MatchCount(0, false)
        );
        LottoManager lottoManager = new FakeLottoManager(matchResults);
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);

        winningRecord.match(winningNumber, lottoManager);
        return winningRecord;
    }

    @Test
    @DisplayName("[SUCCESS] 구매 금액이 0이면 수익률은 0으로 계산된다")
    void calculate_profit_returns_zero_when_purchase_amount_is_zero() {
        // given
        long purchaseAmount = 0L;
        WinningRecord winningRecord = new WinningRecord(purchaseAmount);

        List<MatchCount> matchResults = List.of(
                new MatchCount(6, false),
                new MatchCount(5, true)
        );
        LottoManager lottoManager = new FakeLottoManager(matchResults);
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);

        // when
        winningRecord.match(winningNumber, lottoManager);
        float profit = winningRecord.calculateProfit();

        // then
        assertThat(profit).isZero();
    }

    @Test
    @DisplayName("[SUCCESS] 등수별 당첨금 합계를 구매 금액으로 나눈 값에 100을 곱해 수익률을 계산한다")
    void calculate_profit_returns_expected_percentage_based_on_reward_sum() {
        // given
        long purchaseAmount = 10_000L;
        WinningRecord winningRecord = new WinningRecord(purchaseAmount);

        List<MatchCount> matchResults = List.of(
                new MatchCount(3, false),   // THREE
                new MatchCount(3, false),   // THREE
                new MatchCount(4, false)    // FOUR
        );
        LottoManager lottoManager = new FakeLottoManager(matchResults);
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);

        long expectedRewardSum = THREE.getPrize() * 2L + FOUR.getPrize();
        float expectedProfit = expectedRewardSum / (float) purchaseAmount * 100;

        // when
        winningRecord.match(winningNumber, lottoManager);
        float profit = winningRecord.calculateProfit();

        // then
        assertThat(profit).isEqualTo(expectedProfit);
    }

    @Test
    @DisplayName("[SUCCESS] 당첨이 하나도 없으면 수익률은 0%이다")
    void calculate_profit_returns_zero_when_no_rewards() {
        // given
        long purchaseAmount = 5_000L;
        WinningRecord winningRecord = new WinningRecord(purchaseAmount);

        List<MatchCount> matchResults = List.of(
                new MatchCount(0, false),
                new MatchCount(0, false),
                new MatchCount(0, false)
        );
        LottoManager lottoManager = new FakeLottoManager(matchResults);
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);

        // when
        winningRecord.match(winningNumber, lottoManager);
        float profit = winningRecord.calculateProfit();

        // then
        assertThat(profit).isZero();
    }

    private static class FakeLottoManager extends LottoManager {

        private final List<MatchCount> matchResults;

        private FakeLottoManager(List<MatchCount> matchResults) {
            super(0L); // 실제 로또 생성은 사용하지 않으므로 0으로 호출
            this.matchResults = matchResults;
        }

        @Override
        public List<MatchCount> check(WinningNumber winningNumber) {
            return matchResults;
        }
    }
}