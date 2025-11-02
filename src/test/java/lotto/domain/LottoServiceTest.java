package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Stream;

class LottoServiceTest {

    Lotto lotto;
    LottoService lottoService;
    WinningResult winningResult;

    @BeforeEach
    void init() {
        lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        winningResult = new WinningResult();
        lottoService = new LottoService(winningResult);
    }


    static Stream<Arguments> provideNumbersAndExpected() {
        return Stream.of(
                Arguments.of(List.of(4, 5, 6, 7, 8, 9), "THREE_MATCH", 3),
                Arguments.of(List.of(3, 4, 5, 6, 7, 8), "FOUR_MATCH", 4),
                Arguments.of(List.of(2, 3, 4, 5, 6, 7), "FIVE_MATCH", 5)
        );
    }

    @ParameterizedTest
    @MethodSource("provideNumbersAndExpected")
    @DisplayName("로또 번호와 일치하는 숫자 개수만큼 WinningResult 클래스의 HashMap에 저장이 되어야 한다.")
    void 로또_번호와_일치하는_숫자_개수만큼_WinningResult_클래스의_HashMapd에_저장이_되어야_한다(List<Integer> numbers, String winningRank, int expected) {


        lottoService.initWinning();
        lottoService.generateTickets(expected, () -> new LinkedList<>(numbers));
        lottoService.evaluateWinningResults(1, lotto);

        //then
        Assertions.assertThat(winningResult.getWinningCount(winningRank)).isEqualTo(expected);
        Assertions.assertThat(winningResult.totalWinning()).isEqualTo(expected);
    }


    @Test
    @DisplayName("로또 번호가 5개 일치하고 보너스 번호또한 일치할 경우 FIVE_BONUS_MATCH 의 값이 1이여야한다.")
    void 로또_번호가_5개_일치하고_보너스_번호또한_일치할_경우_FIVE_BONUS_MATCH의_값이_1이여한다() {

        lottoService.generateTickets(1, () -> new LinkedList<>(List.of(2,3,4,5,6,7)));
        lottoService.evaluateWinningResults(2, lotto);

        //then
        Assertions.assertThat(winningResult.getWinningCount("FIVE_BONUS_MATCH")).isEqualTo(1);
    }


    @ParameterizedTest
    @CsvSource(value = {"3, true", "14, false", "10, true"})
    @DisplayName("로또 번호에 보너스 숫자가 없으면 false, 숫자가 있으면 true 여야 한다.")
    void 로또_번호에_보너스_숫자가_없으면_false_숫자가_있으면_true_여야_한다(int bonusNumber, boolean contain) {

        boolean bonus = lottoService.isBonus(bonusNumber, List.of(1, 2, 3, 4, 5, 10));
        Assertions.assertThat(bonus).isEqualTo(contain);
    }



}