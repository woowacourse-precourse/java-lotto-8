package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class RankTest
{
    //보너스 없음
    @Nested
    @DisplayName("보너스가 없는 경우")
    class 보너스가_없는_경우
    {
        //6개
        @Test
        @DisplayName("1등 - 6개 일치")
        void 일등()
        {
            Rank rank = Rank.of(6, false);
            assertThat(rank).isEqualTo(Rank.FIRST);
        }

        @Test
        @DisplayName("1등 - 6개 일치")
        void 이등()
        {
            Rank rank = Rank.of(5, true);
            assertThat(rank).isEqualTo(Rank.SECOND);
        }

        //5개
        @Test
        @DisplayName("1등 - 6개 일치")
        void 삼등()
        {
            Rank rank = Rank.of(5, false);
            assertThat(rank).isEqualTo(Rank.THIRD);
        }

        //4개
        @Test
        @DisplayName("1등 - 6개 일치")
        void 사등()
        {
            Rank rank = Rank.of(4, false);
            assertThat(rank).isEqualTo(Rank.FOURTH);
        }

        //3개
        @Test
        @DisplayName("1등 - 6개 일치")
        void 오등()
        {
            Rank rank = Rank.of(3, false);
            assertThat(rank).isEqualTo(Rank.FIFTH);
        }
    }


    @Nested
    @DisplayName("경계값 테스트")
    class 경계값_테스트
    {
        @Test
        @DisplayName("0개 일치 - 미당첨")
        void 영개_일치()
        {
            Rank rank = Rank.of(0, false);
            assertThat(rank).isEqualTo(Rank.NONE);
        }

        @Test
        @DisplayName("1개 일치 - 미당첨")
        void 한개_일치()
        {
            Rank rank = Rank.of(1, false);
            assertThat(rank).isEqualTo(Rank.NONE);
        }

        @Test
        @DisplayName("2개 일치 - 미당첨")
        void 두개_일치()
        {
            Rank rank = Rank.of(2, false);
            assertThat(rank).isEqualTo(Rank.NONE);
        }
    }
}
