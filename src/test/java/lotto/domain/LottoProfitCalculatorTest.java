package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoProfitCalculatorTest {

    @Test
    @DisplayName("1등 1개 당첨 시 수익률을 계산한다")
    void 일등_1개_당첨_시_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIRST, 1);
        int purchaseAmount = 1000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(200_000_000); // (2,000,000,000 / 1000) * 100
    }

    @Test
    @DisplayName("5등 1개 당첨 시 수익률을 계산한다")
    void 오등_1개_당첨_시_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIFTH, 1);
        int purchaseAmount = 1000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(500); // (5,000 / 1000) * 100
    }

    @Test
    @DisplayName("모두 낙첨 시 수익률은 0이다")
    void 모두_낙첨_시_수익률은_영이다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.NONE, 10);
        int purchaseAmount = 10000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(0);
    }

    @Test
    @DisplayName("여러 등수가 섞인 경우 수익률을 계산한다")
    void 여러_등수가_섞인_경우_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIFTH, 2);  // 5,000 * 2 = 10,000
        matchResult.put(LottoRank.FOURTH, 1); // 50,000 * 1 = 50,000
        matchResult.put(LottoRank.NONE, 2);   // 0 * 2 = 0
        // 총 상금: 60,000원
        int purchaseAmount = 5000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(1200); // (60,000 / 5,000) * 100
    }

    @Test
    @DisplayName("5등 3개 당첨 시 수익률을 계산한다")
    void 오등_3개_당첨_시_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIFTH, 3); // 5,000 * 3 = 15,000
        int purchaseAmount = 5000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(300); // (15,000 / 5,000) * 100
    }

    @Test
    @DisplayName("수익률이 100% 미만인 경우를 계산한다")
    void 수익률이_백퍼센트_미만인_경우를_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIFTH, 1); // 5,000
        matchResult.put(LottoRank.NONE, 9);  // 0
        int purchaseAmount = 10000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(50); // (5,000 / 10,000) * 100
    }

    @Test
    @DisplayName("수익률이 정확히 100%인 경우를 계산한다")
    void 수익률이_정확히_백퍼센트인_경우를_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIFTH, 2); // 5,000 * 2 = 10,000
        int purchaseAmount = 10000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(100);
    }

    @Test
    @DisplayName("모든 등수가 포함된 경우 수익률을 계산한다")
    void 모든_등수가_포함된_경우_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIRST, 1);   // 2,000,000,000
        matchResult.put(LottoRank.SECOND, 1);  // 30,000,000
        matchResult.put(LottoRank.THIRD, 1);   // 1,500,000
        matchResult.put(LottoRank.FOURTH, 1);  // 50,000
        matchResult.put(LottoRank.FIFTH, 1);   // 5,000
        matchResult.put(LottoRank.NONE, 5);    // 0
        // 총 상금: 2,031,555,000원
        int purchaseAmount = 10000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(20315550); // (2,031,555,000 / 10,000) * 100
    }

    @Test
    @DisplayName("빈 결과로 수익률을 계산하면 0이다")
    void 빈_결과로_수익률을_계산하면_영이다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        int purchaseAmount = 5000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(0);
    }

    @Test
    @DisplayName("2등 1개 당첨 시 수익률을 계산한다")
    void 이등_1개_당첨_시_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.SECOND, 1); // 30,000,000
        int purchaseAmount = 5000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(600000); // (30,000,000 / 5,000) * 100
    }

    @Test
    @DisplayName("3등 1개 당첨 시 수익률을 계산한다")
    void 삼등_1개_당첨_시_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.THIRD, 1); // 1,500,000
        int purchaseAmount = 5000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(30000.0); // (1,500,000 / 5,000) * 100
    }

    @Test
    @DisplayName("4등 1개 당첨 시 수익률을 계산한다")
    void 사등_1개_당첨_시_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FOURTH, 1); // 50,000
        int purchaseAmount = 5000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(1000); // (50,000 / 5,000) * 100
    }

    @Test
    @DisplayName("소수점이 포함된 수익률을 정확히 계산한다")
    void 소수점이_포함된_수익률을_정확히_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIFTH, 1); // 5,000
        int purchaseAmount = 14000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isCloseTo(35.71, Offset.offset(0.01)); // (5,000 / 14,000) * 100 ≈ 35.71
    }

    @Test
    @DisplayName("대량 구매 후 일부 당첨 시 수익률을 계산한다")
    void 대량_구매_후_일부_당첨_시_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FOURTH, 2);  // 50,000 * 2 = 100,000
        matchResult.put(LottoRank.FIFTH, 5);   // 5,000 * 5 = 25,000
        matchResult.put(LottoRank.NONE, 93);   // 0 * 93 = 0
        // 총 상금: 125,000원
        int purchaseAmount = 100000; // 100장 구매

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(125); // (125,000 / 100,000) * 100
    }

    @Test
    @DisplayName("같은 등수가 여러 개인 경우 수익률을 계산한다")
    void 같은_등수가_여러_개인_경우_수익률을_계산한다() {
        // given
        HashMap<LottoRank, Integer> matchResult = new HashMap<>();
        matchResult.put(LottoRank.FIFTH, 10); // 5,000 * 10 = 50,000
        int purchaseAmount = 10000;

        // when
        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(500); // (50,000 / 10,000) * 100
    }
}
