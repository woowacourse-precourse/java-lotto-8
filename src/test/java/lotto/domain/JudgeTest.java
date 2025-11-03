package lotto.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class JudgeTest {
    private List<Integer> parseCsv(String csv) {
        String[] tokens = csv.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token.trim()));
        }
        return numbers;
    }

    private Lotto lottoFromCsv(String csv) {
        return new Lotto(parseCsv(csv));
    }

    @ParameterizedTest
    @CsvSource({
            "'1,2,3,4,5,6', FIRST",
            "'1,2,3,4,5,7', SECOND",
            "'1,2,3,4,5,8', THIRD",
            "'1,2,3,4,8,9', FOURTH",
            "'1,2,3,8,9,10', FIFTH",
            "'1,2,9,10,11,12', MISS"
    })
    void 당첨번호를_비교해_올바른_Rank를_반환(String ticketCsv, Rank expected) {
        List<Integer> winMain = parseCsv("1,2,3,4,5,6");
        int bonus = 7;

        WinningNumbers winning = new WinningNumbers(winMain, bonus);
        Lotto ticket = new Lotto(parseCsv(ticketCsv));

        assertThat(Judge.judge(ticket, winning)).isEqualTo(expected);
    }
}
