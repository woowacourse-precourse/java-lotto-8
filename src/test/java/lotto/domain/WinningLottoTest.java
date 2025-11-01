package lotto.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningLottoTest {
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        Lotto winningNumbers = LottoFixture.createLotto(1, 2, 3, 4, 5, 6);
        LottoNumber bonusNumber = new LottoNumber(6);

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 유효한_당첨_번호와_보너스_번호로_WinningLotto_객체_생성_테스트() {
        Lotto winningNumbers = LottoFixture.createLotto(1, 2, 3, 4, 5, 6);
        LottoNumber bonusNumber = new LottoNumber(7);

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        assertThat(winningLotto.getWinningLotto()).isEqualTo(winningNumbers);
        assertThat(winningLotto.getBonus()).isEqualTo(bonusNumber);
    }

    @ParameterizedTest
    @MethodSource("rankTestData")
    void 당첨_순위_테스트(Lotto lotto, Rank expectedRank) {
        WinningLotto winningLotto = new WinningLotto(
                LottoFixture.createLotto(1, 2, 3, 4, 5, 6),
                new LottoNumber(7));

        Rank result = winningLotto.determineRank(lotto);

        assertThat(result).isEqualTo(expectedRank);
    }

    private static Stream<Arguments> rankTestData() {
        return Stream.of(
                Arguments.of(LottoFixture.createLotto(1, 2, 3, 4, 5, 6), Rank.FIRST),
                Arguments.of(LottoFixture.createLotto(1, 2, 3, 4, 5, 7), Rank.SECOND),
                Arguments.of(LottoFixture.createLotto(1, 2, 3, 4, 5, 8), Rank.THIRD),
                Arguments.of(LottoFixture.createLotto(1, 2, 3, 4, 44, 45), Rank.FOURTH),
                Arguments.of(LottoFixture.createLotto(1, 2, 3, 43, 44, 45), Rank.FIFTH),
                Arguments.of(LottoFixture.createLotto(1, 2, 42, 43, 44, 45), Rank.MISS),
                Arguments.of(LottoFixture.createLotto(40, 41, 42, 43, 44, 45), Rank.MISS)
        );
    }
}
