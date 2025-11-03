package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.domain.LottoNumber;
import lotto.domain.LottoNumberParser;
import lotto.helper.LottoNumberHelper;
import org.junit.jupiter.api.Test;

class LottoNumberParserTest {

    @Test
    void 로또숫자에서_int변환() {
        List<Integer> values = LottoNumberParser.toInts(LottoNumberHelper.toLottoNumbers(1, 2, 3));

        assertThat(values).containsExactly(1, 2, 3);
    }

    @Test
    void int에서_로또숫자반환() {
        List<LottoNumber> result = LottoNumberParser.toLottoNumbers(List.of(1, 2, 3));

        assertThat(result).isEqualTo(LottoNumberHelper.toLottoNumbers(1, 2, 3));
    }
}