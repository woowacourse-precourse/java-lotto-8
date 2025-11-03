package lotto.Model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RankTest {
    @Test
    @DisplayName("입력받은 일치 개수와 보너스 볼 일치 여부에 따른 등수 반환 테스트")
    void Rank_getMatchRankTest() {
        assert(Rank.getMatchRank(6, false) == Rank.FIRST);
        assert(Rank.getMatchRank(5, true ) == Rank.SECOND);
        assert(Rank.getMatchRank(5, false) == Rank.THIRD);
        assert(Rank.getMatchRank(4, true ) == Rank.FOURTH);
        assert(Rank.getMatchRank(3, false) == Rank.FIFTH);
        assert(Rank.getMatchRank(2, false) == Rank.MISS);
    }

    @Test
    @DisplayName("들수에 따른 상금 반환 테스트")
    void Rank_getPrizeMoneyTest() {
        assert (Rank.FIRST.getPrizeMoney() == 2_000_000_000);
        assert (Rank.SECOND.getPrizeMoney() == 30_000_000);
        assert (Rank.THIRD.getPrizeMoney() == 1_500_000);
        assert (Rank.FOURTH.getPrizeMoney() == 50_000);
        assert (Rank.FIFTH.getPrizeMoney() == 5_000);
        assert (Rank.MISS.getPrizeMoney() == 0);
    }

    @Test
    @DisplayName("등수에 따른 일치 개수 반환 테스트")
    void Rank_getMatchCountTest() {
        assert (Rank.FIRST.getMatchCount() == 6);
        assert (Rank.SECOND.getMatchCount() == 5);
        assert (Rank.THIRD.getMatchCount() == 5);
        assert (Rank.FOURTH.getMatchCount() == 4);
        assert (Rank.FIFTH.getMatchCount() == 3);
        assert (Rank.MISS.getMatchCount() == 0);
    }

    @Test
    @DisplayName("등수에 따른 보너스 볼 일치 여부 반환 테스트")
    void Rank_getMatchBonusTest() {
        assert (!Rank.FIRST.getMatchBonus());
        assert (Rank.SECOND.getMatchBonus());
        assert (!Rank.THIRD.getMatchBonus());
        assert (!Rank.FOURTH.getMatchBonus());
        assert (!Rank.FIFTH.getMatchBonus());
        assert (!Rank.MISS.getMatchBonus());
    }

    @Test
    @DisplayName("콤마로 구분된 문자열을 통한 상금 반환 테스트")
    void Rank_getPrizeMoneyFormattedTest() {
        assert (Rank.FIRST.getPrizeMoneyFormatted().equals("2,000,000,000"));
        assert (Rank.SECOND.getPrizeMoneyFormatted().equals("30,000,000"));
        assert (Rank.THIRD.getPrizeMoneyFormatted().equals("1,500,000"));
        assert (Rank.FOURTH.getPrizeMoneyFormatted().equals("50,000"));
        assert (Rank.FIFTH.getPrizeMoneyFormatted().equals("5,000"));
        assert (Rank.MISS.getPrizeMoneyFormatted().equals("0"));
    }
}
