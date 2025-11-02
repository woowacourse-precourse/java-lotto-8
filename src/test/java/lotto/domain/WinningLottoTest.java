package lotto.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("WinningLotto를 생성할 때 보너스 번호가 범위를 벗어나면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, -1, 46})
    void WinningLotto를_생성할_때_보너스_번호가_범위를_벗어나면_예외가_발생한다(int bonusNumber) {
        WinningNumbers winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> WinningLotto.of(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("WinningLotto를 생성할 때 보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6})
    void WinningLotto를_생성할_때_보너스_번호가_당첨_번호와_중복되면_예외가_발생한다(int bonusNumber) {
        WinningNumbers winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> WinningLotto.of(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("WinningLotto를 정상적으로 생성할 수 있다")
    @ParameterizedTest
    @ValueSource(ints = {7, 8, 9, 10, 11, 12})
    void WinningLotto를_정상적으로_생성할_수_있다(int bonusNumber) {
        WinningNumbers winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = WinningLotto.of(winningNumbers, bonusNumber);

        assertThat(winningLotto).isNotNull();
    }

    @DisplayName("match 메서드는 Lotto와 일치하는 번호 수와 보너스 번호 일치 여부에 따라 정확한 Rank를 반환한다")
    @ParameterizedTest
    @CsvSource(value = {
            "1,2,3,4,5,6:7:1,2,3,4,5,6:true:FIRST",
            "1,2,3,4,5,6:7:1,2,3,4,5,7:true:SECOND",
            "1,2,3,4,5,6:7:1,2,3,4,5,10:false:THIRD",
            "1,2,3,4,5,6:7:1,2,3,4,10,11:false:FOURTH",
            "1,2,3,4,5,6:7:1,2,3,10,11,12:false:FIFTH",
            "1,2,3,4,5,6:7:10,11,12,13,14,15:false:NONE"
    }, delimiter = ':')
    void match_메서드는_Lotto와_일치하는_번호_수와_보너스_번호_일치_여부에_따라_정확한_Rank를_반환한다(
            String winningStr, int bonusNumber, String lottoStr, boolean hasBonus, String expectedRank
    ) {
        List<Integer> winningNumbersList = Stream.of(winningStr.split(","))
                .map(Integer::parseInt)
                .toList();
        List<Integer> lottoNumbersList = Stream.of(lottoStr.split(","))
                .map(Integer::parseInt)
                .toList();

        WinningNumbers winningNumbers = WinningNumbers.of(winningNumbersList);
        WinningLotto winningLotto = WinningLotto.of(winningNumbers, bonusNumber);
        Lotto lotto = Lotto.of(lottoNumbersList);

        Rank rank = winningLotto.match(lotto);

        assertThat(rank.name()).isEqualTo(expectedRank);
    }
}