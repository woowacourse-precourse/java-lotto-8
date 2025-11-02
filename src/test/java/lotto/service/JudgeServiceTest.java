package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import lotto.domain.entity.Lotto;
import lotto.domain.entity.Rank;
import lotto.domain.entity.Statistics;
import lotto.domain.entity.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JudgeServiceTest {

    @Test
    @DisplayName("8번의 복권 구매에 대해서 당첨 번호: 1,2,3,4,5,6 / 보너스 번호: 7 기준으로 당첨 통계를 계산한다.")
    void 당첨통계_계산() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(8, 21, 23, 41, 42, 43)),
                new Lotto(List.of(3, 5, 11, 16, 32, 38)),
                new Lotto(List.of(7, 11, 16, 35, 36, 44)),
                new Lotto(List.of(1, 8, 11, 31, 41, 42)),
                new Lotto(List.of(13, 14, 16, 38, 42, 45)),
                new Lotto(List.of(7, 11, 30, 40, 42, 43)),
                new Lotto(List.of(2, 13, 22, 32, 38, 45)),
                new Lotto(List.of(1, 3, 5, 14, 22, 45))
        );
        WinningNumbers winning = new WinningNumbers(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                7
        );

        JudgeService service = new JudgeService();

        // when
        Statistics stats = service.judge(lottos, winning);

        // then
        Map<Rank, Integer> view = stats.getCounts();
        assertThat(view.getOrDefault(Rank.FIFTH, 0)).isEqualTo(1);
        assertThat(view.getOrDefault(Rank.FOURTH, 0)).isEqualTo(0);
        assertThat(view.getOrDefault(Rank.THIRD, 0)).isEqualTo(0);
        assertThat(view.getOrDefault(Rank.SECOND, 0)).isEqualTo(0);
        assertThat(view.getOrDefault(Rank.FIRST, 0)).isEqualTo(0);
    }
}