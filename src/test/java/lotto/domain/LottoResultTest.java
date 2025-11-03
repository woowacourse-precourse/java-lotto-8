package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultTest {

    private Map<Rank, Integer> resultMap;

    @BeforeEach
    void setUp() {
        // given
        resultMap = new EnumMap<>(Rank.class);
    }

    @DisplayName("등수별_당첨_개수를_기반으로_총_수익률을_계산한다")
    @Test
    void 등수별_당첨_개수를_기반으로_총_수익률을_계산한다() {
        // given
        // 1등(2,000,000,000원) 1개, 5등(5,000원) 2개 당첨
        // 총 상금 = (2,000,000,000 * 1) + (5,000 * 2) = 2,000,010,000원
        // 구입 금액 = 8,000원 (로또 8장 구입)
        resultMap.put(Rank.FIRST, 1);
        resultMap.put(Rank.FIFTH, 2);
        LottoResult result = new LottoResult(resultMap, 8000);

        // when
        // 수익률 계산: (총 상금 ÷ 구입금액) * 100
        // (2,000,010,000 ÷ 8,000) * 100 = 250,001.25 * 100 = 25,000,125.0%
        double profitRate = result.calculateProfitRate();

        // then
        assertThat(profitRate).isEqualTo(25_000_125.0);
    }


    @DisplayName("수익률은_소수점_둘째자리에서_반올림된다")
    @Test
    void 수익률은_소수점_둘째자리에서_반올림된다() {
        // given
        resultMap.put(Rank.FIFTH, 1); // 5등: 5,000원
        LottoResult result = new LottoResult(resultMap, 3333);

        // when
        double rate = result.calculateProfitRate();

        // then
        // (5000 / 3333 * 100) = 150.015 → 150.0 으로 반올림
        assertThat(rate).isEqualTo(150.0);
    }

    @DisplayName("당첨이_없을_경우_수익률은_0이다")
    @Test
    void 당첨이_없을_경우_수익률은_0이다() {
        // given
        resultMap.put(Rank.NONE, 3);
        LottoResult result = new LottoResult(resultMap, 3000);

        // when
        double rate = result.calculateProfitRate();

        // then
        assertThat(rate).isEqualTo(0);
    }
}
