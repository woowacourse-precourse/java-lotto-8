package lotto.domain;

import java.util.List;
import java.util.stream.Stream;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LottoTest {

    @DisplayName("로또 번호가 6개가 아닌 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @MethodSource("provideLottoCase")
    void validate_lottoLengthMustSix(List<Integer> input) {
        Assertions.assertThatThrownBy(() -> new Lotto(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    private static Stream<Arguments> provideLottoCase() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5)),
                Arguments.of(List.of(45)),
                Arguments.of(List.of(5, 8, 13, 25))
        );
    }
}
