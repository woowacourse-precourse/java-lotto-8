package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PersonalTest {

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    void 보너스_번호_중복_예외() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 6; // 당첨 번호와 중복된 번호

        assertThatThrownBy(() -> new LottoRankCalculator(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("로또 번호가 정확히 6개일 때 정상 생성")
    void 로또_번호_6개_정상_생성() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(lotto.getNumbers()).hasSize(6);
        assertThat(lotto.getNumbers()).containsExactlyInAnyOrder(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("로또 번호가 6개 미만이면 예외 발생")
    void 로또_번호_6개_미만_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개여야 합니다");
    }


    @Test
    @DisplayName("로또 번호와 당첨 번호의 일치 개수에 따라 Rank 계산이 올바른지 확인")
    void 일치_개수에_따른_순위_계산() {
        LottoRankCalculator calculator = new LottoRankCalculator(List.of(1, 2, 3, 4, 5, 6), 7);

        Rank rank3개 = calculator.calculateRank(List.of(1, 2, 3, 10, 11, 12));
        Rank rank5개 = calculator.calculateRank(List.of(1, 2, 3, 4, 5, 10));
        Rank rank6개 = calculator.calculateRank(List.of(1, 2, 3, 4, 5, 6));

        assertThat(rank3개).isEqualTo(Rank.FIFTH);   // 3개 일치 → 5등
        assertThat(rank5개).isEqualTo(Rank.THIRD);   // 5개 일치 → 3등
        assertThat(rank6개).isEqualTo(Rank.FIRST);   // 6개 일치 → 1등
    }

    @Test
    @DisplayName("보너스 번호 일치에 따른 2등 확인")
    void 보너스_번호_일치_2등_계산() {
        LottoRankCalculator calculator = new LottoRankCalculator(List.of(1, 2, 3, 4, 5, 6), 7);

        Rank rankWithBonus = calculator.calculateRank(List.of(1, 2, 3, 4, 5, 7)); // 5개 + 보너스
        assertThat(rankWithBonus).isEqualTo(Rank.SECOND); // 2등
    }
}
