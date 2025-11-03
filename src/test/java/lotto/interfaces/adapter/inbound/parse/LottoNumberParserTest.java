package lotto.interfaces.adapter.inbound.parse;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoNumberParserTest {
    @Test
    @DisplayName("로또 번호 파싱 기능 테스트")
    void 로또_번호_파싱_기능_테스트() {
        // give
        Parser<List<String>> lottoParser = new LottoNumberParser();
        String message = "1,2,3,4,5,6";

        // when
        List<String> parse = lottoParser.parse(message);

        // then
        assertThat(parse).isEqualTo(List.of("1", "2", "3", "4", "5", "6"));
    }
}
