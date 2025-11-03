package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import lotto.exception.ErrorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoTest {

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호 개수가 6개 미만이면 예외 발생")
    @Test
    void lottoNumberCountLessThanSixTest() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_LOTTO_NUMBER_COUNT.getMessage());
    }

    @DisplayName("로또 번호의 범위가 벗어나면 예외 발생")
    @ParameterizedTest
    @CsvSource(value = {
            "0,2,3,4,5,6",      // 1 미만
            "1,2,3,4,5,46"      // 45 초과
    })
    void invalidLottoNumberTest(String numbers) {
        // given
        List<Integer> lottoNumbers = Arrays.stream(numbers.split(","))
                .map(Integer::parseInt)
                .toList();

        // when & then
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_LOTTO_NUMBER_COUNT.getMessage());
    }

    @DisplayName("로또 생성 성공 테스트")
    @Test
    void lottoTest() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        String expected = "[1, 2, 3, 4, 5, 6]";

        // when
        Lotto lotto = new Lotto(numbers);

        // then
        assertThat(lotto.toString()).isEqualTo(expected);
    }

    @DisplayName("로또 비교 테스트")
    @ParameterizedTest
    @CsvSource(value = {
            "10,11,12,13,14,15:6",      // 6개 일치
            "11,12,13,14,15,16:5",      // 5개 일치
            "12,13,14,15,16,17:4",      // 4개 일치
            "13,14,15,16,17,18:3",      // 3개 일치
            "14,15,16,17,18,19:2",      // 2개 일치
            "15,16,17,18,19,20:1",      // 1개 일치
            "16,17,18,19,20,21:0"       // 0개 일치
    }, delimiter = ':')
    void compareTest(String numberString, int expected) {
        // given
        List<Integer> numbers = Arrays.stream(numberString.split(","))
                .map(Integer::parseInt)
                .toList();
        Lotto lotto1 = new Lotto(numbers);
        Lotto lotto2 = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        // when
        int equalNumberCount = lotto1.compare(lotto2);

        // then
        assertThat(equalNumberCount).isEqualTo(expected);
    }

    @DisplayName("로또 번호 포함 테스트")
    @Test
    void containsNumberTest() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int number1 = 1;
        int number2 = 10;

        // when
        boolean isContains1 = lotto.contains(number1);
        boolean isContains2 = lotto.contains(number2);

        // then
        assertThat(isContains1).isTrue();
        assertThat(isContains2).isFalse();
    }
}
