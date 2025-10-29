package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class WinningNumberTest {

    private static WinningNumber winningNumber;

    @BeforeEach
    void setUp() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        winningNumber = new WinningNumber(lotto, bonusNumber);
    }

    @ParameterizedTest
    @CsvSource(value = {
        "'1, 2, 3, 4 ,5, 6', 1", // 1등
        "'1, 2, 3, 4 ,5, 7', 2", // 2등
        "'1, 2, 3, 4 ,5, 45', 3", // 3등
        "'1, 2, 3, 4 ,44, 45', 4", // 4등
        "'1, 2, 3, 43 ,44, 45', 5", // 5등
        "'1, 2, 42, 43 ,44, 45', 6", // 나머지
        "'1, 41, 42, 43 ,44, 45', 6", // 나머지
        "'40, 41, 42, 43 ,44, 45', 6", // 나머지
    })
    void matchTest(String generatedLotto, int prizeId) throws Exception {
        // given
        Lotto lotto = new Lotto(parseNumber(generatedLotto));

        // when
        Prize prize = winningNumber.match(lotto);

        // then
        assertThat(prize.getId()).isEqualTo(prizeId);
    }
//    }

    private List<Integer> parseNumber(String winning) {
        return Arrays.stream(winning.split(","))
                     .map(String::trim)
                     .map(Integer::parseInt)
                     .toList();
    }
}