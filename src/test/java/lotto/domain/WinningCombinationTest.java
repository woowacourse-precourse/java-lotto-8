package lotto.domain;

import java.util.List;
import java.util.stream.Stream;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class WinningCombinationTest {

    @Test
    void 팩토리메서드_of로_인스턴스를_생성한다() {
        // given
        Lotto lotto = Lotto.fromInput("1,2,3,4,5,6");
        LottoNumber BonusNumber = LottoNumber.fromInput("7");

        // when
        WinningCombination winningCombination = WinningCombination.of(lotto, BonusNumber);

        // then
        assertThat(winningCombination).isNotNull();
    }

    @Test
    void 로또번호와_당첨번호가_일치하는_갯수를_반환한다() {
        // given
        Lotto winningNumber = Lotto.fromInput("1,2,3,4,5,6");
        LottoNumber BonusNumber = LottoNumber.fromInput("7");
        WinningCombination winningCombination = WinningCombination.of(winningNumber, BonusNumber);

        List<LottoNumber> lottoNumbers = Stream.of(1, 3, 5, 7, 9, 11)
                .map(LottoNumber::from)
                .toList();

        // when
        int matchCount = winningCombination.countMatches(lottoNumbers);

        // then
        assertThat(matchCount).isEqualTo(3);
    }

    @Test
    void 로또번호와_보너스번호의_일치여부를_반환한다() {
        // given
        Lotto winningNumber = Lotto.fromInput("1,2,3,4,5,6");
        LottoNumber BonusNumber = LottoNumber.fromInput("7");
        WinningCombination winningCombination = WinningCombination.of(winningNumber, BonusNumber);

        List<LottoNumber> lottoNumbers = Stream.of(1, 3, 5, 7, 9, 11)
                .map(LottoNumber::from)
                .toList();

        // when
        boolean isBonusMatched = winningCombination.isBonusMatched(lottoNumbers);

        // then
        assertThat(isBonusMatched).isTrue();
    }


}