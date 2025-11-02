package lotto.domain.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottoMatcherTest {

    private static Lotto lotto(int a, int b, int c, int d, int e, int f) {
        return new Lotto(List.of(a, b, c, d, e, f));
    }

    @Nested
    @DisplayName("단일 로또 판정")
    class SingleJudge {

        @Test
        @DisplayName("6개 일치 → FIRST")
        void judge_first() {
            WinningNumbers wn = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
            Lotto ticket = lotto(1,2,3,4,5,6);
            assertThat(new LottoMatcher().judgeRank(ticket, wn)).isEqualTo(Rank.FIRST);
        }

        @Test
        @DisplayName("5개 + 보너스 → SECOND")
        void judge_second() {
            WinningNumbers wn = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
            Lotto ticket = lotto(1,2,3,4,5,7); // 5개 + 보너스
            assertThat(new LottoMatcher().judgeRank(ticket, wn)).isEqualTo(Rank.SECOND);
        }

        @Test
        @DisplayName("5개 (보너스 불일치) → THIRD")
        void judge_third() {
            WinningNumbers wn = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
            Lotto ticket = lotto(1,2,3,4,5,45); // 5개만
            assertThat(new LottoMatcher().judgeRank(ticket, wn)).isEqualTo(Rank.THIRD);
        }

        @Test
        @DisplayName("4개 → FOURTH, 3개 → FIFTH, 그 외 → MISS")
        void judge_others() {
            WinningNumbers wn = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
            assertThat(new LottoMatcher().judgeRank(lotto(1,2,3,4,45,44), wn)).isEqualTo(Rank.FOURTH);
            assertThat(new LottoMatcher().judgeRank(lotto(1,2,3,45,44,43), wn)).isEqualTo(Rank.FIFTH);
            assertThat(new LottoMatcher().judgeRank(lotto(1,2,45,44,43,42), wn)).isEqualTo(Rank.MISS);
        }
    }

    @Nested
    @DisplayName("다수 로또 집계")
    class Aggregate {

        @Test
        @DisplayName("여러 장을 등수별 개수로 집계한다 (EnumMap<Rank, Integer>)")
        void tally_counts_by_rank() {
            WinningNumbers wn = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
            Lottos lottos = Lottos.of(List.of(
                    lotto(1,2,3,4,5,6),     // FIRST
                    lotto(1,2,3,4,5,7),     // SECOND
                    lotto(1,2,3,4,5,45),    // THIRD
                    lotto(1,2,3,4,45,44),   // FOURTH
                    lotto(1,2,3,45,44,43),  // FIFTH
                    lotto(1,2,45,44,43,42)  // MISS
            ));

            Map<Rank, Integer> counts = new LottoMatcher().tally(lottos, wn);

            // 기대 카운트
            assertThat(counts.get(Rank.FIRST)).isEqualTo(1);
            assertThat(counts.get(Rank.SECOND)).isEqualTo(1);
            assertThat(counts.get(Rank.THIRD)).isEqualTo(1);
            assertThat(counts.get(Rank.FOURTH)).isEqualTo(1);
            assertThat(counts.get(Rank.FIFTH)).isEqualTo(1);
            assertThat(counts.get(Rank.MISS)).isEqualTo(1);

            // Map 구현체는 EnumMap이어도 무방(선택 검증)
            assertThat(counts).isInstanceOf(EnumMap.class);
        }

        @Test
        @DisplayName("집계 결과에 모든 Rank 키가 포함되어야 한다(0개라도)")
        void contains_all_ranks_even_zero() {
            WinningNumbers wn = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
            Lottos lottos = Lottos.of(List.of(
                    lotto(1,2,3,4,5,6) // FIRST 하나만
            ));
            Map<Rank, Integer> counts = new LottoMatcher().tally(lottos, wn);

            for (Rank r : Rank.values()) {
                assertThat(counts.containsKey(r)).isTrue();
            }
        }
    }
}
