package domain;

import lotto.domain.Lotto;
import lotto.domain.LottoService;
import lotto.domain.WinningResult;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Stream;

class LottoServiceTest {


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

        //given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningResult winningResult = new WinningResult();
        LottoService lottoService = new LottoService(winningResult);

        //when
        lottoService.initWinning();
        lottoService.generateTickets(expected, () -> new LinkedList<>(numbers));
        lottoService.evaluateWinningResults(1, lotto);

        //then
        Assertions.assertThat(winningResult.getWinningCount(winningRank)).isEqualTo(expected);
        Assertions.assertThat(winningResult.totalWinning()).isEqualTo(expected);
    }


    @Test
    @DisplayName("로또 번호와 일치하는 숫자 개수만큼 WinningResult 클래스의 HashMap에 저장이 되어야 한다.")
    void 로또_번호와_일치하는_숫자_개수만큼_WinningResult_클래스의_HashMap에_저장이_되어야_한다1() {

        //given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningResult winningResult = new WinningResult();
        LottoService lottoService = new LottoService(winningResult);

        //when
        lottoService.generateTickets(1, () -> new LinkedList<>(List.of(2,3,4,5,6,7)));
        lottoService.evaluateWinningResults(2, lotto);

        //then
        Assertions.assertThat(winningResult.getWinningCount("FIVE_BONUS_MATCH")).isEqualTo(1);
    }


}