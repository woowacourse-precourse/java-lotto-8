package lotto.domain.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {

    @ParameterizedTest(name = "매칭 {0}, 보너스 {1} → {2}")
    @CsvSource({
            "6, false, FIRST",
            "5, true,  SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "3, false, FIFTH"
    })
    @DisplayName("매칭 개수와 보너스 여부에 따라 적절한 Rank를 반환한다.")
    void 랭크_매핑_검증(int match, boolean bonus, Rank expected) {
        assertThat(Rank.of(match, bonus)).contains(expected);
    }

    @ParameterizedTest(name = "매칭 {0}, 보너스 {1} → 미당첨")
    @CsvSource({
            "2, false",
            "1, false",
            "0, false"
    })
    @DisplayName("매칭이 부족하면 Rank는 비어있다.")
    void 랭크_없음_검증(int match, boolean bonus) {
        assertThat(Rank.of(match, bonus)).isEqualTo(Optional.empty());
    }
}