package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class LottoCalculatorTest {

    @Test
    void calculate() {

        //given
        Map<Rank, Integer> result = new HashMap<>();
        result.put(Rank.FIFTH, 1);
        int money = 1000;
        LottoCalculator lottoCalculator = new LottoCalculator(result, money);

        //when
        String revenue = lottoCalculator.calculate();

        //then
        assertThat(revenue.contains("500")).isEqualTo(true);
    }
}