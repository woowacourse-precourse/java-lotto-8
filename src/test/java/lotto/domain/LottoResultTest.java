package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoResultTest {
    private Map<Rank, Long> defaultStates;

    @BeforeEach
    void setUp() {
        defaultStates = new EnumMap<>(Rank.class);
        Arrays.stream(Rank.values()).forEach(rank -> defaultStates.put(rank, 0L));
    }

    @Test
    void 총_당첨_금액_계산_테스트() {
        defaultStates.put(Rank.FIFTH, 2L);
        defaultStates.put(Rank.FOURTH, 4L);
        LottoResult lottoResult = new LottoResult(defaultStates);

        long totalPrize = lottoResult.calculateTotalPrize();

        assertThat(totalPrize).isEqualTo(210_000L);
    }

    @Test
    void 수익률_소수점_둘째_자리에서의_반올림_테스트() {
        defaultStates.put(Rank.FIFTH, 1L);
        LottoResult lottoResult = new LottoResult(defaultStates);
        Money purchaseAmount = new Money(8_000);

        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(62.5);
    }
}
