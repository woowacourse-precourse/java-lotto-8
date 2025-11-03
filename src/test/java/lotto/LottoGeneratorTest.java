package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoGeneratorTest {
    @DisplayName("LottoGenerator는 유효한 Lotto 객체를 생성해야 한다.")
    @Test
    void 로또_객체_생성_테스트() {
        // given
        LottoGenerator lottoGenerator = new LottoGenerator();

        // when & then
        assertThatCode(lottoGenerator::generateLottoNumber)
                .doesNotThrowAnyException();

        Lotto lotto = lottoGenerator.generateLottoNumber();
        assertThat(lotto).isNotNull();
    }
}
