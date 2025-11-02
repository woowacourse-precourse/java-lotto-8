package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RankTest {

    @DisplayName("일치하는 개수와 보너스 볼 일치 여부에 따라 Rank를 반환한다.")
    @Test
    void findByMatch() throws Exception {
        // given
        Rank result1 = Rank.findByMatch(6, false);
        Rank result2 = Rank.findByMatch(5, true);
        Rank result3 = Rank.findByMatch(5, false);
        Rank result4 = Rank.findByMatch(4, false);
        Rank result5 = Rank.findByMatch(3, false);

        // when

        // then
        Assertions.assertThat(result1.getDescription()).isEqualTo("6개 일치 (2,000,000,000원)");
        Assertions.assertThat(result2.getDescription()).isEqualTo("5개 일치, 보너스 볼 일치 (30,000,000원)");
        Assertions.assertThat(result3.getDescription()).isEqualTo("5개 일치 (1,500,000원)");
        Assertions.assertThat(result4.getDescription()).isEqualTo("4개 일치 (50,000원)");
        Assertions.assertThat(result5.getDescription()).isEqualTo("3개 일치 (5,000원)");
    }


}