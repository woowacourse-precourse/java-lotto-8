package lotto.domain.result;

import lotto.domain.LottoWinnerNumber;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoBonusNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static lotto.domain.result.LottoRank.FIRST;
import static lotto.domain.result.LottoRank.SECOND;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class LottoWinnerResultTest {

    @DisplayName("로또 등수에 맞춰 개수를 저장한다.")
    @Test
    void 로또_등수에_맞춰_개수를_저장한다() {

        LottoWinnerNumber lottoWinnerNumber = new LottoWinnerNumber(new Lotto(List.of(1, 2, 3, 4, 5, 6)), new LottoBonusNumber(7));

        List<Lotto> lottos = List.of(
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(1,2,3,4,5,7)),
                new Lotto(List.of(1,2,3,4,5,7))
        );

        LottoWinnerResult winnerResult = new LottoWinnerResult(lottoWinnerNumber, lottos);
        Map<LottoRank, RankCount> result = winnerResult.getResult();

        assertThat(result.get(FIRST).getCount())
                .isEqualTo(2);

        assertThat(result.get(SECOND).getCount())
                .isEqualTo(2);
    }

}