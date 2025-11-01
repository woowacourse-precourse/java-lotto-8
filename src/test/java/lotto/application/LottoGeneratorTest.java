package lotto.application;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.port.NumberGenerator;
import org.junit.jupiter.api.Test;

class LottoGeneratorTest {

    @Test
    void 정상적인_숫자_생성기면_Lotto가_생성된다() {
        NumberGenerator stub = () -> List.of(1, 2, 3, 4, 5, 6);
        LottoGenerator generator = new LottoGenerator(stub);

        assertThatCode(generator::generate)
                .doesNotThrowAnyException();
    }

    @Test
    void 잘못된_숫자_생성기가_잘못된_집합을_반환하면_예외() {
        NumberGenerator stub = () -> List.of(1, 2, 3, 4, 5, 5);
        LottoGenerator generator = new LottoGenerator(stub);

        assertThatThrownBy(generator::generate)
                .isInstanceOf(IllegalArgumentException.class);
    }
}
