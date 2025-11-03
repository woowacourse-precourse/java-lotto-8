package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.model.Lotto;
import org.junit.jupiter.api.Test;

public class LottoMatcherTest {

    @Test
    void 로또_번호와_당첨번호_3개_일치_테스트() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 20, 30));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        int matchCount = LottoMatcher.countMatches(lotto, winningNumbers);

        assertThat(matchCount).isEqualTo(3);
    }

    @Test
    void 로또_번호와_당첨번호_불일치_테스트() {
        Lotto lotto = new Lotto(List.of(10, 20, 30, 40, 41, 42));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        int matchCount = LottoMatcher.countMatches(lotto, winningNumbers);

        assertThat(matchCount).isEqualTo(0);
    }

    @Test
    void 로또_번호가_보너스_번호_일치_테스트() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 20, 30));
        int bonusNumber = 10;

        boolean result = LottoMatcher.isBonusMatch(lotto, bonusNumber);

        assertThat(result).isTrue();
    }

    @Test
    void 로또_번호가_보너스_번호_불일치_테스트() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 20, 30));
        int bonusNumber = 7;

        boolean result = LottoMatcher.isBonusMatch(lotto, bonusNumber);

        assertThat(result).isFalse();
    }
}
