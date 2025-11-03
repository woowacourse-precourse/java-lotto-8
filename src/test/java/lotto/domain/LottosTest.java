package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottosTest {

    @DisplayName("Lottos 객체 생성 시 로또 목록을 저장하고 개수를 반환한다.")
    @Test
    void createLottos() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 12));
        List<Lotto> lottoList = List.of(lotto1, lotto2);

        // when
        Lottos lottos = new Lottos(lottoList);

        // then
        assertThat(lottos.getCount()).isEqualTo(2);
    }

    @DisplayName("getLottos()로 반환된 리스트는 수정할 수 없다.")
    @Test
    void getLottosShouldBeUnmodifiable() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Lotto> lottoList = new java.util.ArrayList<>(); // 수정 가능한 리스트 생성
        lottoList.add(lotto1);

        Lottos lottos = new Lottos(lottoList);

        // when
        List<Lotto> retrievedLottos = lottos.getLottos();

        // then
        assertThatThrownBy(() -> retrievedLottos.add(new Lotto(List.of(7, 8, 9, 10, 11, 12))))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @DisplayName("Lottos 생성 시 방어적 복사를 수행해야 한다.")
    @Test
    void lottosConstructorShouldPerformDefensiveCopy() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Lotto> originalList = new java.util.ArrayList<>();
        originalList.add(lotto1);

        // when
        Lottos lottos = new Lottos(originalList);
        originalList.add(new Lotto(List.of(7, 8, 9, 10, 11, 12)));

        // then
        assertThat(lottos.getCount()).isEqualTo(1);
    }

    @DisplayName("당첨 통계를 정확히 계산해야 한다.")
    @Test
    void calculateStatisticsShouldReturnCorrectResult() {
        // given
        Lottos lottos = createTestLottosForStatistics();
        WinningLotto winningLotto = createTestWinningLotto();

        // when
        LottoResult result = lottos.calculateStatistics(winningLotto);
        Map<Rank, Integer> statistics = result.getStatistics();

        // then
        assertThat(statistics)
                .containsEntry(Rank.FIRST, 1)
                .containsEntry(Rank.SECOND, 1)
                .containsEntry(Rank.FIFTH, 1)
                .containsEntry(Rank.MISS, 1)
                .doesNotContainKey(Rank.THIRD)
                .doesNotContainKey(Rank.FOURTH);
    }

    private Lottos createTestLottosForStatistics() {
        return new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 2등
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 5등
                new Lotto(List.of(1, 2, 10, 11, 13, 14)) // Miss
        ));
    }

    private WinningLotto createTestWinningLotto() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        return new WinningLotto(winningNumbers, 7); // 보너스 7
    }
}
