package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("로또 등수 관련 기능 테스트")
public class LottoRankTest {

    @DisplayName("[성공 ]일치 개수와 보너스 여부로 올바른 순위를 찾는다")
    @ParameterizedTest(name = "match={0}, bonus={1} => {2}")
    @MethodSource("정상_케이스")
    void 일치개수와_보너스여부로_순위를_찾는다(int matchCount, boolean hasBonus, LottoRank expected) {
        // act
        Optional<LottoRank> actual = LottoRank.findBy(matchCount, hasBonus);

        // assert
        assertThat(actual).contains(expected);
    }

    static Stream<Arguments> 정상_케이스() {
        return Stream.of(
                Arguments.of(6, false, LottoRank.FIRST),
                Arguments.of(5, true, LottoRank.SECOND),
                Arguments.of(5, false, LottoRank.THIRD),
                Arguments.of(4, false, LottoRank.FOURTH),
                Arguments.of(3, false, LottoRank.FIFTH)
        );
    }

    @DisplayName("[성공 ]해당하는 순위가 없으면 Optional.empty()를 반환한다")
    @ParameterizedTest(name = "match={0}, bonus={1} => empty")
    @MethodSource("비정상_케이스")
    void 순위가_없으면_빈값을_반환한다(int matchCount, boolean hasBonus) {
        // act
        Optional<LottoRank> actual = LottoRank.findBy(matchCount, hasBonus);

        // assert
        assertThat(actual).isEmpty();
    }

    static Stream<Arguments> 비정상_케이스() {
        return Stream.of(
                Arguments.of(2, false),
                Arguments.of(2, true),
                Arguments.of(1, false),
                Arguments.of(0, false),
                Arguments.of(7, false),
                Arguments.of(-1, false)
        );
    }
}
