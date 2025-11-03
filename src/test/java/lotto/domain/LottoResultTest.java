package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoResultTest {
    private LottoResult lottoResult;

    @BeforeEach
    void setUp() {
        lottoResult = new LottoResult();
    }

    @Test
    @DisplayName("초기 등수 개수 생성")
    void countIsZero() {
        for (Rank rank : Rank.values()) {
            assertThat(lottoResult.getCount(rank)).isZero();
        }
    }

    @Test
    @DisplayName("등수 개수 증가")
    void incrementRankCount() {
        lottoResult.incrementRankCount(Rank.FIRST);
        lottoResult.incrementRankCount(Rank.FIRST);

        assertThat(lottoResult.getCount(Rank.FIRST)).isEqualTo(2);
    }
}
