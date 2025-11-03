package lotto;

import lotto.Enum.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class RankTest {
    @DisplayName("번호가 6개 일치 시 1등이 반환된다.")
    @Test
    void 번호가_6개_일치_시_1등이_반환된다() {
        assertThat(Rank.of(6, false)).isEqualTo(Rank.FIRST);
    }

    @DisplayName("번호가 5개 일치 및 보너스 일치 시 2등이 반환된다.")
    @Test
    void 번호가_5개_일치_및_보너스_일치_시_2등이_반환된다() {
        assertThat(Rank.of(5, true)).isEqualTo(Rank.SECOND);
    }

    @DisplayName("번호가 5개 일치 및 보너스 미일치 시 3등이 반환된다.")
    @Test
    void 번호가_5개_일치_및_보너스_미일치_시_3등이_반환된다() {
        assertThat(Rank.of(5, false)).isEqualTo(Rank.THIRD);
    }   
    
    @DisplayName("번호가 4개 일치 시 4등이 반환된다.")
    @Test
    void 번호가_4개_일치_시_4등이_반환된다() {
        assertThat(Rank.of(4, false)).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("번호가 3개 일치 시 5등이 반환된다.")
    @Test
    void 번호가_3개_일치_시_5등이_반환된다() {
        assertThat(Rank.of(3, false)).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("동일 번호가 2개 이하일 경우 낙첨으로 판단한다.")
    @Test
    void 동일_번호가_2개_이하일_경우_낙첨으로_판단한다() {
        assertThat(Rank.of(2, false)).isEqualTo(Rank.NONE);
    }
}


