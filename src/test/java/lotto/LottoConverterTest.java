package lotto;

import lotto.constants.ErrorMessage;
import lotto.util.LottoConverter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoConverterTest {

    @Test
    void 숫자_문자열을_int로_정확히_변환() {
        // given
        String input = "8000";

        // when
        int result = LottoConverter.stringToInt(input);

        // then
        assertThat(result).isEqualTo(8000);
    }

    @Test
    void 숫자가_아닌_문자열_변환_시도_시_예외_발생() {
        // given
        String input = "1000j";

        // when & then
        assertThatThrownBy(() -> LottoConverter.stringToInt(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈_문자열_변환_시도_시_예외_발생() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> LottoConverter.stringToInt(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void null_변환_시도_시_예외_발생() {
        // given
        String input = null;

        // when & then
        assertThatThrownBy(() -> LottoConverter.stringToInt(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 정수_리스트가_정렬되어_쉼표와_공백으로_연결된_문자열로_변환된다() {
        // given
        List<Integer> numbers = List.of(6, 1, 45, 2, 30, 11);

        // when
        String result = LottoConverter.integerListToString(numbers);

        // then
        assertThat(result).isEqualTo("1, 2, 6, 11, 30, 45");
    }

    @Test
    void 빈_리스트는_빈_문자열로_변환된다() {
        // given
        List<Integer> numbers = List.of();

        // when
        String result = LottoConverter.integerListToString(numbers);

        // then
        assertThat(result).isEqualTo("");
    }

    @Test
    void 한_개의_요소가_있는_리스트는_쉼표없이_변환된다() {
        // given
        List<Integer> numbers = List.of(42);

        // when
        String result = LottoConverter.integerListToString(numbers);

        // then
        assertThat(result).isEqualTo("42");
    }

    @Test
    void 쉼표_구분_문자열이_정수_리스트로_변환된다() {
        // given
        String input = "1,2,3,4,5,6";

        // when
        List<Integer> result = LottoConverter.stringToIntegerList(input);

        // then
        assertThat(result).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    void 공백이_포함된_쉼표_구분_문자열이_정수_리스트로_변환된다() {
        // given
        String input = "1, 2, 3, 4, 5, 6";

        // when
        List<Integer> result = LottoConverter.stringToIntegerList(input);

        // then
        assertThat(result).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    void 숫자가_아닌_값이_포함된_문자열_변환_시_예외가_발생한다() {
        // given
        String input = "1,2,a,4,5,6";

        // when & then
        assertThatThrownBy(() -> LottoConverter.stringToIntegerList(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_NOT_NUMERIC);
    }

    @Test
    void 빈_값이_포함된_문자열_변환_시_예외가_발생한다() {
        // given
        String input = "1,2,,4,5,6";

        // when & then
        assertThatThrownBy(() -> LottoConverter.stringToIntegerList(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_NOT_NUMERIC);
    }

    @Test
    void 수익률_62_5가_올바른_형식으로_변환된다() {
        // given
        double rate = 62.5;

        // when
        String result = LottoConverter.formatProfitRate(rate);

        // then
        assertThat(result).isEqualTo("62.5");
    }

    @Test
    void 수익률_62_55가_둘째_자리에서_반올림되어_62_6이_된다() {
        // given
        double rate = 62.55;

        // when
        String result = LottoConverter.formatProfitRate(rate);

        // then
        assertThat(result).isEqualTo("62.6");
    }

    @Test
    void 수익률_62_54가_둘째_자리에서_버림되어_62_5가_된다() {
        // given
        double rate = 62.54;

        // when
        String result = LottoConverter.formatProfitRate(rate);

        // then
        assertThat(result).isEqualTo("62.5");
    }

    @Test
    void 수익률_500_0이_올바른_형식으로_변환된다() {
        // given
        double rate = 500.0;

        // when
        String result = LottoConverter.formatProfitRate(rate);

        // then
        assertThat(result).isEqualTo("500.0");
    }

    @Test
    void 수익률_1000_0이_천단위_쉼표와_함께_변환된다() {
        // given
        double rate = 1234.5;

        // when
        String result = LottoConverter.formatProfitRate(rate);

        // then
        assertThat(result).isEqualTo("1,234.5");
    }

    @Test
    void 상금_5000이_천단위_쉼표와_함께_변환된다() {
        // given
        long prize = 5000L;

        // when
        String result = LottoConverter.formatPrize(prize);

        // then
        assertThat(result).isEqualTo("5,000");
    }

    @Test
    void 상금_30000000이_천단위_쉼표와_함께_변환된다() {
        // given
        long prize = 30000000L;

        // when
        String result = LottoConverter.formatPrize(prize);

        // then
        assertThat(result).isEqualTo("30,000,000");
    }

    @Test
    void 상금_2000000000이_천단위_쉼표와_함께_변환된다() {
        // given
        long prize = 2000000000L;

        // when
        String result = LottoConverter.formatPrize(prize);

        // then
        assertThat(result).isEqualTo("2,000,000,000");
    }
}