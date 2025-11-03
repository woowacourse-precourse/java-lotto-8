package lotto.parser;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoParserTest {

    @Test
    @DisplayName("쉼표로 구분된 문자열을 Lotto 객체로 변환해야 한다")
    void shouldParseCommaSeparatedStringToLotto() {
        // given
        String rawNumbers = "1,2,3,4,5,6";

        // when
        Lotto lotto = LottoParser.parse(rawNumbers);

        // then
        assertThat(lotto.getNumbers())
                .extracting(LottoNumber::value)
                .containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("빈 문자열이나 공백은 무시하고 Lotto 객체로 변환해야 한다")
    void shouldIgnoreEmptyOrWhitespaceTokens_whenParsing() {
        // given
        String rawNumbers = ",1,  , 2,,3, 4 , 5 ,6,";

        // when
        Lotto lotto = LottoParser.parse(rawNumbers);

        // then
        assertThat(lotto.getNumbers())
                .extracting(LottoNumber::value)
                .containsExactly(1, 2, 3, 4, 5, 6);
    }
}
