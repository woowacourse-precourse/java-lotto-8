package lotto.model.lottonumber;

import lotto.model.BonusNumber;
import lotto.model.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class WinningLottoTest {
    private static Stream<Arguments> provideLottoRankTestCases() {
        return Stream.of(
                Arguments.of("로또 번호 모두 맞을 때 FIRST 랭크를 반환한다"
                        , List.of(1, 2, 3, 4, 5, 6), 7, Rank.FIRST),
                Arguments.of("로또 번호 5개 맞고 보너스 번호도 맞을때 SECOND 랭크를 반환한다"
                        , List.of(1, 2, 3, 4, 5, 7), 7, Rank.SECOND),
                Arguments.of("로또 번호 5개 맞고 보너스 번호 안맞을때 THIRD 랭크를 반환한다"
                        , List.of(1, 2, 3, 4, 5, 8), 7, Rank.THIRD),
                Arguments.of("로또 번호 4개 맞고 보너스 번호 맞을때 FOURTH 랭크를 반환한다"
                        , List.of(1, 2, 3, 4, 7, 8), 7, Rank.FOURTH),
                Arguments.of("로또 번호 4개 맞고 보너스 번호 안맞을때 FOURTH 랭크를 반환한다"
                        , List.of(1, 2, 3, 4, 8, 9), 7, Rank.FOURTH),
                Arguments.of("로또 번호 3개 맞고 보너스 번호 맞을때 FIFTH 랭크를 반환한다"
                        , List.of(1, 2, 3, 7, 8, 9), 7, Rank.FIFTH),
                Arguments.of("로또 번호 3개 맞고 보너스 번호 안맞을때 FIFTH 랭크를 반환한다"
                        , List.of(1, 2, 3, 8, 9, 10), 7, Rank.FIFTH),
                Arguments.of("로또 번호 2개 맞고 보너스 번호 맞을때 NONE 랭크를 반환한다"
                        , List.of(1, 2, 7, 8, 9, 10), 7, Rank.NONE),
                Arguments.of("로또 번호 2개 맞고 보너스 번호 안맞을때 NONE 랭크를 반환한다"
                        , List.of(1, 2, 8, 9, 10, 11), 7, Rank.NONE),
                Arguments.of("로또 번호 1개 맞고 보너스 번호 맞을때 NONE 랭크를 반환한다"
                        , List.of(1, 7, 8, 9, 10, 11), 7, Rank.NONE),
                Arguments.of("로또 번호 1개 맞고 보너스 번호 안맞을때 NONE 랭크를 반환한다"
                        , List.of(1, 8, 9, 10, 11, 12), 7, Rank.NONE),
                Arguments.of("로또 번호 0개 맞고 보너스 번호 안맞을때 NONE 랭크를 반환한다"
                        , List.of(7, 8, 9, 10, 11, 12), 7, Rank.NONE),
                Arguments.of("로또 번호 0개 맞고 보너스 번호 안맞을때 NONE 랭크를 반환한다"
                        , List.of(8, 9, 10, 11, 12, 13), 7, Rank.NONE)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("provideLottoRankTestCases")
    @DisplayName("당첨 로또 등수 검증시")
    void success_winningLottoCheckRankTest(String description, List<Integer> userLottoNumbers, int bonusNumber, Rank expected) {
        // given
        List<Integer> winningLottoNumber = List.of(1, 2, 3, 4, 5, 6);
        WinningLotto winningLotto = WinningLotto.of(Lotto.of(winningLottoNumber), BonusNumber.of(7));
        // when
        // then
        Rank rank = winningLotto.calculateRank(Lotto.of(userLottoNumbers));
        assertThat(rank).isEqualTo(expected);
    }
}