package lotto.domain.constants;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RankTest {

    @Test
    void 당첨_로또_상금_확인() {
        // given
        final Rank miss = Rank.of(0, Boolean.FALSE);
        final Rank fifth = Rank.of(3, Boolean.FALSE);
        final Rank fourth = Rank.of(4, Boolean.FALSE);
        final Rank third = Rank.of(5, Boolean.FALSE);
        final Rank second = Rank.of(5, Boolean.TRUE);
        final Rank first = Rank.of(6, Boolean.FALSE);

        // then
        assertThat(miss.getPrize()).isZero();
        assertThat(fifth.getPrize()).isEqualTo(5_000);
        assertThat(fourth.getPrize()).isEqualTo(50_000);
        assertThat(third.getPrize()).isEqualTo(1_500_000);
        assertThat(second.getPrize()).isEqualTo(30_000_000);
        assertThat(first.getPrize()).isEqualTo(2_000_000_000);
    }
}