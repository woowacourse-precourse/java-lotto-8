package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoRankTest {

    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST_PRIZE",
            "5, true, SECOND_PRIZE",
            "5, false, THIRD_PRIZE",
            "4, false, FOURTH_PRIZE",
            "3, false, FIFTH_PRIZE"
    })
    void 로또_당첨_등수_테스트(int matchesCount, boolean hasBonusNumber, LottoRank lottoRank) {
        // given
        LottoRank rank = LottoRank.of(matchesCount, hasBonusNumber);

        // when, then
        assertThat(rank).isEqualTo(lottoRank);
    }

    @ParameterizedTest
    @CsvSource({
            "2, true",
            "2, false",
            "1, true",
            "1, false",
            "0, true",
            "0, false"
    })
    void 로또_당첨_안됨_테스트(int matchesCount, boolean hasBonusNumber) {
        // given
        LottoRank rank = LottoRank.of(matchesCount, hasBonusNumber);

        // when, then
        assertThat(rank).isEqualTo(LottoRank.NONE);
    }
}
