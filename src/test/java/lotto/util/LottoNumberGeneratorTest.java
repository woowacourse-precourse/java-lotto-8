package lotto.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoNumberGeneratorTest {

    @Test
    @DisplayName("로또 숫자 6개가 잘 생성되는지 테스트")
    void lottoNumberReturnTest() {
        List<Integer> lottoNumber = LottoNumberGenerator.lottoNumberReturn();
        Assertions.assertThat(lottoNumber.size()).isEqualTo(6);
    }
}