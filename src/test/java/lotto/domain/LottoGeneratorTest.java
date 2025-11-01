package lotto.domain;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class LottoGeneratorTest {

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 금액이_1000원단위가_아니면_예외발생() {
        LottoGenerator generator = new LottoGenerator();

        assertThatThrownBy(() -> generator.generate(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.INVALID_PURCHASE_AMOUNT_UNIT);
    }

    @DisplayName("구입 금액이 1000원 미만이면 예외가 발생한다.")
    @Test
    void 금액이_1000원_미만이면_예외발생() {
        LottoGenerator generator = new LottoGenerator();

        assertThatThrownBy(() -> generator.generate(500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.INVALID_PURCHASE_AMOUNT_UNIT);
    }

    @DisplayName("입력 금액에 따라 올바른 개수의 로또가 생성된다.")
    @Test
    void 금액에_따른_로또_개수_확인() {
        LottoGenerator generator = new LottoGenerator();
        Lottos lottos = generator.generate(3000);

        assertThat(lottos.getLottos()).hasSize(3);
    }

    @DisplayName("생성된 로또 번호는 1~45 범위의 중복되지 않은 6개의 숫자여야 한다.")
    @Test
    void 로또번호_유효성_검증() {
        LottoGenerator generator = new LottoGenerator();
        Lottos lottos = generator.generate(1000);

        Lotto lotto = lottos.getLottos().get(0);
        assertThat(lotto.getNumbers())
                .hasSize(6)
                .doesNotHaveDuplicates()
                .allMatch(n -> n >= 1 && n <= 45);
    }

    @DisplayName("정확히 1000원일 때 예외가 발생하지 않는다.")
    @Test
    void 정확히_1000원일때_정상동작() {
        LottoGenerator generator = new LottoGenerator();

        assertThatCode(() -> generator.generate(1000))
                .doesNotThrowAnyException();
    }
}
