package lotto.service;

import lotto.domain.*;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

class ResultServiceTest {
    ResultService resultService;

    @BeforeEach
    void init(){
        resultService = new ResultService();
    }

    @Test
    void 결과_생성_기능_테스트(){
        //given
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)), // SIX_MATCH
                new Lotto(List.of(1,2,3,4,5,7)), // FIVE_AND_BONUS_MATCH (5 + bonus)
                new Lotto(List.of(1,2,3,4,5,8)), // FIVE_MATCH
                new Lotto(List.of(1,2,3,4,9,10)), // FOUR_MATCH
                new Lotto(List.of(1,2,3,11,12,13)), // THREE_MATCH
                new Lotto(List.of(31,32,33,34,35,36)) // ZERO_MATCH
        ));
        WinningLotto winning = new WinningLotto(new Lotto(List.of(1,2,3,4,5,6)), 7);
        //when
        Result result = resultService.createResult(lottos, winning);
        //then
        Assertions.assertThat(result.getCount(Rank.SIX_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.FIVE_AND_BONUS_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.FIVE_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.FOUR_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.THREE_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.ZERO_MATCH)).isEqualTo(1);

    }

    @ParameterizedTest
    @DisplayName("결과를 비교하여 가져올 수 있다.")
    @MethodSource("fetchValidatedBonusTestValue")
    void fetchValidatedBonusTest(List<Integer> numbers, List<Integer> winningNumbers, int bonusNumbers, int costNumber,
                                 Rank except) {
        //given
        List<Lotto> lottosFactory = new ArrayList<>();
        lottosFactory.add(new Lotto(numbers));
        Lottos lottos = new Lottos(lottosFactory);
        Money cost = new Money(costNumber);

        Lotto winningNumber = new Lotto(winningNumbers);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumbers);
        //when
        Result result = resultService.createResult(lottos, winningLotto);
        //then
        Assertions.assertThat(result.calculateProfitPercent(cost)).isEqualTo((float) except.getPrize() / cost.getAmount() * 100);
    }

    private static Stream<Arguments> fetchValidatedBonusTestValue() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), List.of(1, 2, 3, 4, 5, 6), 9, 1000, Rank.SIX_MATCH),
                Arguments.of(List.of(30, 41, 42, 43, 44, 29), List.of(30, 41, 42, 43, 44, 45), 29, 1000, Rank.FIVE_AND_BONUS_MATCH)
        );
    }
}