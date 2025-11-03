package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import lotto.domain.dto.LottosDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoMachineTest {

    private static class TestNumberGenerator implements NumberGenerator {
        private final List<Integer> numbers;

        public TestNumberGenerator(List<Integer> numbers) {
            this.numbers = numbers;
        }

        @Override
        public List<Integer> generateNonDuplicated(int startInclusive, int endInclusive, int count) {
            return numbers;
        }
    }

    @ParameterizedTest
    @MethodSource("validPurchaseCases")
    @DisplayName("금액에 따라 로또를 구매한다")
    void 금액에_따라_로또를_구매한다(int amount, int expectedCount) {
        NumberGenerator numberGenerator = new TestNumberGenerator(List.of(1, 2, 3, 4, 5, 6));
        LottoMachine lottoMachine = new LottoMachine(numberGenerator);
        Money money = new Money(amount);

        Lottos lottos = lottoMachine.createLottos(money);

        LottosDto lottosDto = lottos.getLottos();
        assertThat(lottosDto.lottos()).hasSize(expectedCount);
    }

    static Stream<Arguments> validPurchaseCases() {
        return Stream.of(
                Arguments.of(1000, 1),
                Arguments.of(5000, 5),
                Arguments.of(100000, 100)
        );
    }

    @ParameterizedTest
    @MethodSource("invalidAmountCases")
    @DisplayName("잘못된 금액으로 구매하면 예외가 발생한다")
    void 잘못된_금액으로_구매하면_예외가_발생한다(int amount) {
        NumberGenerator numberGenerator = new TestNumberGenerator(List.of(1, 2, 3, 4, 5, 6));
        LottoMachine lottoMachine = new LottoMachine(numberGenerator);
        Money money = new Money(amount);

        assertThatThrownBy(() -> lottoMachine.createLottos(money))
                .isInstanceOf(IllegalArgumentException.class);
    }

    static Stream<Arguments> invalidAmountCases() {
        return Stream.of(
                Arguments.of(1500), // 1000원 단위 아님
                Arguments.of(500),  // 1000원 미만
                Arguments.of(0)     // 0원
        );
    }

    @Test
    @DisplayName("생성된 로또는 NumberGenerator가 생성한 번호를 가진다")
    void 생성된_로또는_NumberGenerator가_생성한_번호를_가진다() {
        NumberGenerator numberGenerator = new TestNumberGenerator(List.of(7, 8, 9, 10, 11, 12));
        LottoMachine lottoMachine = new LottoMachine(numberGenerator);
        Money money = new Money(1000);

        Lottos lottos = lottoMachine.createLottos(money);

        LottosDto lottosDto = lottos.getLottos();
        assertThat(lottosDto.lottos().get(0).numbers()).containsExactly(7, 8, 9, 10, 11, 12);
    }
}
