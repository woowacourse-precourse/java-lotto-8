package lotto.domain;

import lotto.constants.LottoRank;
import lotto.dto.LottoResult;
import lotto.dto.WinningLotto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LottoResultCheckerTest {

    @Test
    void 로또_당첨_결과를_반환한다() {
        LottoResultChecker lottoResultChecker = new LottoResultChecker();
        List<Lotto> lottos = List.of(
                new Lotto(List.of(8, 21, 23, 41, 42, 43)),
                new Lotto(List.of(3, 5, 11, 16, 32, 38)),
                new Lotto(List.of(7, 11, 16, 35, 36, 44)),
                new Lotto(List.of(1, 8, 11, 31, 41, 42)),
                new Lotto(List.of(13, 14, 16, 38, 42, 45)),
                new Lotto(List.of(7, 11, 30, 40, 42, 43)),
                new Lotto(List.of(2, 13, 22, 32, 38, 45)),
                new Lotto(List.of(1, 3, 5, 14, 22, 45))
        );
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7
        );

        LottoResult lottoResult = lottoResultChecker.check(lottos, winningLotto);

        assertEquals(
                Map.of(
                        LottoRank.FIFTH, 1,
                        LottoRank.FOURTH, 0,
                        LottoRank.THIRD, 0,
                        LottoRank.SECOND, 0,
                        LottoRank.FIRST, 0
                ),
                lottoResult.lottoRankMatchResult()
        );
        assertEquals(BigDecimal.valueOf(62.5), lottoResult.returnRate());
    }
}
