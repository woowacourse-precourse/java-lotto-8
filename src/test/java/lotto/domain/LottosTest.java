package lotto.domain;

import java.util.List;
import java.util.Map;
import lotto.dto.LottoDTO;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottosTest {

    @DisplayName("당첨 통계를 정확하게 계산한다.")
    @Test
    void calculate_statistics() {
        Lotto mainLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(mainLotto, 7);

        Lotto lotto1 = new Lotto(List.of(12, 13, 14, 15, 16, 17));  // MISS
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 7));        // SECOND
        Lotto lotto3 = new Lotto(List.of(1, 2, 11, 12, 21, 22));    // MISS
        Lottos lottos = new Lottos(List.of(lotto1, lotto2, lotto3));

        Map<Rank, Integer> statistics = lottos.calculateStatistics(winningLotto);

        Assertions.assertThat(statistics.get(Rank.SECOND)).isEqualTo(1);
        Assertions.assertThat(statistics.get(Rank.MISS)).isEqualTo(2);
        Assertions.assertThat(statistics.get(Rank.THIRD)).isEqualTo(0);
    }

    @DisplayName("Lottos 객체를 List<LottoDTO>로 전달한다.")
    @Test
    void convert_to_dtoList() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(11, 12, 13, 14, 15, 16));

        Lottos lottos = new Lottos(List.of(lotto1, lotto2));
        List<LottoDTO> dtoList = lottos.toDto();

        Assertions.assertThat(dtoList).hasSize(2);
        Assertions.assertThat(dtoList.get(0).numbers()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
        Assertions.assertThat(dtoList.get(1).numbers()).isEqualTo(List.of(11, 12, 13, 14, 15, 16));
    }
}
