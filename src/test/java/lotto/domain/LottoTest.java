package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    private static final String ERROR_TAG = "[ERROR]";

    private static final int LOTTO_SIZE = 6;
    private static final int START_NUMBER = 1;
    private static final List<Integer> TOO_MANY_NUMBERS = range(START_NUMBER, LOTTO_SIZE + 1);
    private static final List<Integer> TOO_FEW_NUMBERS = range(START_NUMBER, LOTTO_SIZE - 1);
    private static final List<Integer> DUPLICATE_NUMBERS = List.of(1, 2, 3, 4, 5, 5);
    private static final List<Integer> VALID_NUMBERS = range(START_NUMBER, LOTTO_SIZE);

    @Test
    @DisplayName("정상 로또 생성")
    void lottoNormal() {
        Lotto lotto = Lotto.of(VALID_NUMBERS);
        assertThat(lotto).isEqualTo(Lotto.of(VALID_NUMBERS));
    }

    @Test
    @DisplayName("로또 번호 개수가 6개를 초과하면 예외 발생")
    void lottoSizeOver() {
        assertLottoException(TOO_MANY_NUMBERS);
    }

    @Test
    @DisplayName("로또 번호 개수가 6개 미만이면 예외 발생")
    void lottoSizeUnder() {
        assertLottoException(TOO_FEW_NUMBERS);
    }

    @Test
    @DisplayName("로또 번호 중복이 있으면 예외 발생")
    void lottoDuplicate() {
        assertLottoException(DUPLICATE_NUMBERS);
    }

    @Test
    @DisplayName("포함되있는 숫자 반환(1 - true, 7 - false)")
    void containsNumber() {
        Lotto lotto = Lotto.of(VALID_NUMBERS);

        assertThat(lotto.contains(LottoNumber.from(START_NUMBER))).isTrue();
        assertThat(lotto.contains(LottoNumber.from(LOTTO_SIZE + 1))).isFalse();
    }

    @Test
    @DisplayName("두 로또 간 일치 번호 개수를 계산 기능")
    void match() {
        Lotto winningLotto = Lotto.of(VALID_NUMBERS);
        Lotto userLotto = Lotto.of(VALID_NUMBERS);

        int matchCount = winningLotto.match(userLotto);

        assertThat(matchCount).isEqualTo(6);
    }

    private static List<Integer> range(int start, int end) {
        return IntStream.rangeClosed(start, end).boxed().toList();
    }

    private void assertLottoException(List<Integer> numbers) {
        assertThatThrownBy(() -> Lotto.of(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_TAG);
    }
}
