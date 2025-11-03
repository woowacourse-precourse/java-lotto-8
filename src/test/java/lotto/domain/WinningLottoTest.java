package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    private Lotto winningNumbers;

    @BeforeEach
    void setUp() {
        winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createWinningLottoWithDuplicateBonusFail() {
        // given
        int duplicateBonusNumber = 6;

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, duplicateBonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("사용자 로또와 비교하여 정확한 당첨 등급(Rank)을 반환한다.")
    @ParameterizedTest
    @MethodSource("provideLottoAndExpectedRank")
    void matchTest(Lotto userLotto, LottoRank expectedRank) {
        // given
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7); // 보너스 7

        // when
        LottoRank resultRank = winningLotto.match(userLotto);

        // then
        assertThat(resultRank).isEqualTo(expectedRank);
    }

    static Stream<Arguments> provideLottoAndExpectedRank() {
        return Stream.of(
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)), LottoRank.FIRST),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 7)), LottoRank.SECOND),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 8)), LottoRank.THIRD),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 8, 9)), LottoRank.FOURTH),
                Arguments.of(new Lotto(List.of(1, 2, 3, 8, 9, 10)), LottoRank.FIFTH),
                Arguments.of(new Lotto(List.of(1, 2, 8, 9, 10, 11)), LottoRank.MISS),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 40)), LottoRank.THIRD)
        );
    }
}