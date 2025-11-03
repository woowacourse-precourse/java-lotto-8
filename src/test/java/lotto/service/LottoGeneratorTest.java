package lotto.service;

import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoGeneratorTest {

    @Test
    @DisplayName("로또 생성 테스트")
    public void generateLottoTest() {
        LottoGenerator lottoGenerator = new LottoGenerator();

        Lotto lotto  = lottoGenerator.generateLotto();

        assertThat(lotto).isNotNull();

        assertThat(lotto.getNumbers()).isSorted();
    }
}
