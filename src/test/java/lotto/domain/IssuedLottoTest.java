package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class IssuedLottoTest {

    private Lotto winningLotto;
    private LottoNumber bonusNumber;

    @BeforeEach
    void setUp() {
        winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        bonusNumber = new LottoNumber("7");
    }

    @DisplayName("당첨 통계 계산")
    @Test
    void calculateResults() {
        IssuedLotto issuedLotto = new IssuedLotto(List.of(
                new Lotto(List.of(1, 2, 3, 40, 41, 42)),
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))));

        Map<LottoRank, Integer> results = issuedLotto.calculateResults(winningLotto, bonusNumber);

        assertThat(results.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(results.get(LottoRank.SECOND)).isEqualTo(0);
        assertThat(results.get(LottoRank.THIRD)).isEqualTo(0);
        assertThat(results.get(LottoRank.FOURTH)).isEqualTo(0);
        assertThat(results.get(LottoRank.FIFTH)).isEqualTo(1);
    }
}
