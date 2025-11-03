package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.exception.ErrorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;

class LottosTest {

    @ParameterizedTest
    @NullAndEmptySource
    @EmptySource
    @NullSource
    void nullOrEmptyLottosTest(List<Lotto> lottos) { // given
        // when & then
        assertThatThrownBy(() -> new Lottos(lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.NO_ELEMENT_LOTTOS.getMessage());
    }

    @DisplayName("Lottos 생성 성공")
    @Test
    void lottosTest() {
        // given
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(2, 3, 4, 5, 6, 7))
        );
        String expected = "[1, 2, 3, 4, 5, 6]\n[2, 3, 4, 5, 6, 7]";

        // when
        Lottos lottos = new Lottos(lottoList);

        // then
        assertThat(lottos.count()).isEqualTo(2);
        assertThat(lottos.toString()).isEqualTo(expected);
    }
}
