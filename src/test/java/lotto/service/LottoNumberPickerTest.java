package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.domain.lotto.LottoAttribute;
import lotto.service.generator.LottoNumberPicker;
import lotto.service.generator.RandomLottoNumberPicker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoNumberPickerTest {
    private LottoNumberPicker lottoNumberPicker;

    @BeforeEach
    void setUp() {
        lottoNumberPicker = new RandomLottoNumberPicker();
    }

    @Test
    @DisplayName("만들어진 숫자는 오름차순, 고유성, 크기, 범위를 만족한다.")
    void generateWithAscending() {
        List<Integer> lottoNumberList = lottoNumberPicker.getLottoNumberList();

        assertThat(lottoNumberList).hasSize(LottoAttribute.COUNT.getValue());

        Set<Integer> unique = new HashSet<>(lottoNumberList);
        assertThat(unique).hasSize(lottoNumberList.size());

        int min = LottoAttribute.MIN.getValue();
        int max = LottoAttribute.MAX.getValue();
        assertThat(lottoNumberList).allMatch(n -> n >= min && n <= max);

        for (int i = 1; i < lottoNumberList.size(); i++) {
            assertThat(lottoNumberList.get(i - 1)).isLessThan(lottoNumberList.get(i));
        }
    }
}
