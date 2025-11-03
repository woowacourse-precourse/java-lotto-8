package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("LottoMachine 클래스")
class LottoMachineTest {

    private LottoMachine lottoMachine;

    @BeforeEach
    void setUp() {
        lottoMachine = new LottoMachine();
    }

    @DisplayName("로또 발행 메소드: 요청한 개수만큼의 로또 리스트를 반환한다")
    @ParameterizedTest
    @ValueSource(ints = {0, 5, 8})
    void givenNumber(int numberOfLottos) {
        // given
        //인자로 받는 numberOfLottos

        // when
        List<Lotto> lottos = lottoMachine.generateLotto(numberOfLottos);

        // then
        assertThat(lottos).hasSize(numberOfLottos);
    }

    @Nested
    @DisplayName("당첨 순위 결정")
    class DetermineRankTest {

        // given
        private final Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        private final int bonusNumber = 7;

        @Test
        @DisplayName("여러 장의 로또에 대해 순위를 올바르게 계산하여 리스트로 반환한다.")
        void givenMultipleLottos() {
            // given
            Lotto lotto1st = new Lotto(List.of(1, 2, 3, 4, 5, 6)); // 1등
            Lotto lotto2nd = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 2등
            Lotto lotto3rd = new Lotto(List.of(1, 2, 3, 4, 5, 8)); // 3등
            Lotto lotto4th = new Lotto(List.of(1, 2, 3, 4, 8, 9)); // 4등
            Lotto lotto5th = new Lotto(List.of(1, 2, 3, 8, 9, 10)); // 5등
            Lotto lottoLose = new Lotto(List.of(1, 2, 8, 9, 10, 11)); // 꽝

            List<Lotto> purchasedLottos = List.of(lotto1st, lotto2nd, lotto3rd, lotto4th, lotto5th, lottoLose);

            List<LottoRank> expectedRanks = List.of(
                    LottoRank.FIRST,
                    LottoRank.SECOND,
                    LottoRank.THIRD,
                    LottoRank.FOURTH,
                    LottoRank.FIFTH,
                    LottoRank.LOSE
            );

            // when
            List<LottoRank> ranks = lottoMachine.determineRank(purchasedLottos, winningLotto, bonusNumber);

            // then
            assertThat(ranks).isEqualTo(expectedRanks);
        }

        @Test
        @DisplayName("보너스 번호 유뮤에 따라 2등과 3등을 정확히 구분한다.")
        void givenFiveMatchingNumber_whenDeterminingRank() {
            // given
            Lotto lotto2nd = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 5개 일치 + 보너스 번호 일치
            Lotto lotto3rd = new Lotto(List.of(1, 2, 3, 4, 5, 8)); // 5개만 일치

            List<Lotto> purchasedLottos = List.of(lotto2nd, lotto3rd);

            // when
            List<LottoRank> ranks = lottoMachine.determineRank(purchasedLottos, winningLotto, bonusNumber);

            // then
            assertThat(ranks).containsExactly(LottoRank.SECOND, LottoRank.THIRD);
        }
    }
}
