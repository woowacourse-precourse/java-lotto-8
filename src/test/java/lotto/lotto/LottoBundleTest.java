package lotto.lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import lotto.error.LottoException;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottoBundleTest {

    SoftAssertions softly;

    @BeforeEach
    void setUp() {
        softly = new SoftAssertions();
    }

    @Nested
    @DisplayName("생성자 테스트")
    class ConstructorTest {
        @Test
        @DisplayName("빈 로또 리스트로 생성하면 예외가 발생한다")
        void shouldThrowExceptionWhenLottoListIsEmpty() {
            // given
            List<Lotto> lottoList = List.of();

            // when
            // then
            assertThatThrownBy(() -> new LottoBundle(lottoList))
                    .isInstanceOf(LottoException.class)
                    .hasMessage("[ERROR] 로또가 존재하지 않습니다.");
        }
    }

    @Nested
    @DisplayName("countByRank() 테스트")
    class CountByRankTest {
        @Test
        @DisplayName("당첨 번호으로 각 로또들의 당첨을 집계한다.")
        void shouldCountByRankWhenWinningLottoProvided() {
            // given
            List<Lotto> lottoList = List.of(
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(7, 8, 9, 10, 11, 12)),
                    new Lotto(List.of(13, 14, 15, 16, 17, 18)),
                    new Lotto(List.of(19, 20, 21, 22, 23, 24))
            );
            List<Integer> winningNumbers = List.of(1, 2, 3, 5, 6, 13);
            int bonusNumber = 35;
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

            LottoBundle lottoBundle = new LottoBundle(lottoList);
            // when
            Map<LottoRank, Long> rankMap = lottoBundle.countByRank(winningLotto);

            // then
            softly.assertThat(rankMap)
                    .isNotNull();
            softly.assertThat(rankMap)
                    .hasSize(2);
            softly.assertThat(rankMap.get(LottoRank.THIRD))
                    .isEqualTo(1L);
            softly.assertThat(rankMap.get(LottoRank.MISS))
                    .isEqualTo(3L);
            softly.assertAll();
        }

        @Test
        @DisplayName("1등부터 꽝까지 모든 등급이 정확히 집계된다.")
        void shouldCountAllRanksCorrectly() {
            // given
            List<Lotto> lottoList = List.of(
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                    new Lotto(List.of(1, 2, 3, 4, 10, 11)),
                    new Lotto(List.of(1, 2, 3, 12, 13, 14)),
                    new Lotto(List.of(8, 9, 10, 11, 12, 13))
            );
            List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 7;
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

            LottoBundle lottoBundle = new LottoBundle(lottoList);

            // when
            Map<LottoRank, Long> rankMap = lottoBundle.countByRank(winningLotto);

            // then
            softly.assertThat(rankMap)
                    .isNotNull();
            softly.assertThat(rankMap)
                    .hasSize(6);
            softly.assertThat(rankMap.get(LottoRank.FIRST))
                    .isEqualTo(1L);
            softly.assertThat(rankMap.get(LottoRank.SECOND))
                    .isEqualTo(1L);
            softly.assertThat(rankMap.get(LottoRank.THIRD))
                    .isEqualTo(1L);
            softly.assertThat(rankMap.get(LottoRank.FOURTH))
                    .isEqualTo(1L);
            softly.assertThat(rankMap.get(LottoRank.FIFTH))
                    .isEqualTo(1L);
            softly.assertThat(rankMap.get(LottoRank.MISS))
                    .isEqualTo(1L);
            softly.assertAll();
        }

        @Test
        @DisplayName("같은 등급의 로또 여러 개일 때 카운트가 제대로 증가한다")
        void shouldCountCorrectlyWhenMultipleLottoHaveSameRank() {
            // given
            List<Lotto> lottoList = List.of(
                    new Lotto(List.of(1, 2, 3, 12, 13, 14)),
                    new Lotto(List.of(1, 2, 3, 15, 16, 17)),
                    new Lotto(List.of(1, 2, 3, 18, 19, 20)),

                    new Lotto(List.of(1, 2, 3, 4, 10, 11)),
                    new Lotto(List.of(1, 2, 3, 4, 21, 22)),

                    new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 9))
            );
            List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 7;
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

            LottoBundle lottoBundle = new LottoBundle(lottoList);
            // when
            Map<LottoRank, Long> rankMap = lottoBundle.countByRank(winningLotto);

            // then
            softly.assertThat(rankMap)
                    .isNotNull();
            softly.assertThat(rankMap.get(LottoRank.FIFTH))
                    .isEqualTo(3L);
            softly.assertThat(rankMap.get(LottoRank.FOURTH))
                    .isEqualTo(2L);
            softly.assertThat(rankMap.get(LottoRank.THIRD))
                    .isEqualTo(2L);
            softly.assertAll();
        }
    }

    @Nested
    @DisplayName("toString() 테스트")
    class ToStringTest {
        @Test
        @DisplayName("로또 묶음의 각 번호를 줄바꿈으로 구분하여 반환한다")
        void shouldFormatLottoBundleWithNewlines() {
            // given
            List<Lotto> lottoList = List.of(
                    new Lotto(List.of(3, 1, 5, 6, 2, 4)),
                    new Lotto(List.of(9, 12, 7, 11, 8, 10)),
                    new Lotto(List.of(15, 13, 18, 14, 17, 16)),
                    new Lotto(List.of(22, 19, 24, 20, 23, 21))
            );
            String expected = "[1, 2, 3, 4, 5, 6]\n" +
                    "[7, 8, 9, 10, 11, 12]\n" +
                    "[13, 14, 15, 16, 17, 18]\n" +
                    "[19, 20, 21, 22, 23, 24]";

            LottoBundle lottoBundle = new LottoBundle(lottoList);

            // when
            String actual = lottoBundle.toString();

            // then
            softly.assertThat(actual)
                    .isNotNull();
            softly.assertThat(actual)
                    .isEqualTo(expected);
            softly.assertAll();
        }
    }

}
