package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.helper.LottoNumberHelper;
import org.junit.jupiter.api.Test;

class LottoNumberConvertorTest {

    @Test
    void 로또숫자에서_int변환(){
        List<Integer> values = LottoNumberConvertor.toInts(LottoNumberHelper.toLottoNumbers(1, 2, 3));

        assertThat(values).containsExactly(1, 2, 3);
    }
}