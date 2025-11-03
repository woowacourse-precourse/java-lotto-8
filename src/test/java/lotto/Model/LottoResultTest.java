package lotto.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoResultTest {
    private List<Rank> ranks;
    private LottoResult lottoResult;

    @BeforeEach
    void setUp() {
    }

    @Test
    @DisplayName("로또 결과 테스트")
    void LottoResult_Test() {
        ranks = List.of(Rank.FIRST, Rank.SECOND, Rank.THIRD);
        lottoResult = new LottoResult(ranks);

        assertEquals(Rank.FIRST.getPrizeMoney()
            + Rank.SECOND.getPrizeMoney()
            + Rank.THIRD.getPrizeMoney(),
            lottoResult.getPrizeMoney());

        assertEquals(
                1, lottoResult.getRankCount(Rank.FIRST));
        assertEquals(
                1, lottoResult.getRankCount(Rank.SECOND));
        assertEquals(
                1, lottoResult.getRankCount(Rank.THIRD));
    }

    @Test
    @DisplayName("빈 결과 테스트")
    void LottoResult_EmptyTest() {
        ranks = List.of();
        lottoResult = new LottoResult(ranks);

        assertEquals(0, lottoResult.getPrizeMoney());

        assertEquals(
                0, lottoResult.getRankCount(Rank.FIRST));
        assertEquals(
                0, lottoResult.getRankCount(Rank.SECOND));
        assertEquals(
                0, lottoResult.getRankCount(Rank.THIRD));
    }
}
