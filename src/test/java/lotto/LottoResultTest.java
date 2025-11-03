package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class LottoResultTest {

    @Test
    @DisplayName("각_로또_등수_집계")
    void lottoResultCountsByRank() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        Lotto first = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto second = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto third = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        Lotto fourth = new Lotto(List.of(1, 2, 3, 4, 9, 10));
        Lotto fifth = new Lotto(List.of(1, 2, 3, 11, 12, 13));
        Lotto none = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        List<Lotto> lottos = List.of(first, second, third, fourth, fifth, none);

        LottoResult lottoResult = new LottoResult(lottos, winningLotto, bonusNumber);
        Map<Rank, Integer> result = lottoResult.getResult();

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.THIRD)).isEqualTo(1);
        assertThat(result.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(result.get(Rank.NONE)).isEqualTo(1);
    }
}