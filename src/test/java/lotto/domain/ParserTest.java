package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class ParserTest {
    @Test
    void 쉼표로_구분된_번호들을_받아_Lotto_객체로_반환한다() {
        Parser parser = new Parser();
        String inputString = "1,2,3,4,5,6";

        Lotto parsedLotto = parser.parseNumber(inputString);

        LottoNumber number1 = LottoNumber.from("1");
        LottoNumber number2 = LottoNumber.from("2");
        LottoNumber number3 = LottoNumber.from("3");
        LottoNumber number4 = LottoNumber.from("4");
        LottoNumber number5 = LottoNumber.from("5");
        LottoNumber number6 = LottoNumber.from("6");

        Lotto lotto = Lotto.of(List.of(number1, number2, number3, number4, number5, number6));

        assertThat(parsedLotto).isEqualTo(lotto);
    }

    @Test
    void 번호의_앞과_뒤의_공백은_제거한다() {
        Parser parser = new Parser();
        String inputString = "1   ,   2,  3,  4, 5,6";

        Lotto parsedLotto = parser.parseNumber(inputString);

        LottoNumber number1 = LottoNumber.from("1");
        LottoNumber number2 = LottoNumber.from("2");
        LottoNumber number3 = LottoNumber.from("3");
        LottoNumber number4 = LottoNumber.from("4");
        LottoNumber number5 = LottoNumber.from("5");
        LottoNumber number6 = LottoNumber.from("6");

        Lotto lotto = Lotto.of(List.of(number1, number2, number3, number4, number5, number6));

        assertThat(parsedLotto).isEqualTo(lotto);
    }
}
