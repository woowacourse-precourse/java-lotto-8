package lotto.model.service;

import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.WinningNumbers;
import lotto.model.dto.LottoResultDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoCheckServiceTest {

    private LottoCheckService service;

    @BeforeEach
    void setUp() {
        WinningNumbers winning = new WinningNumbers(
                List.of(3, 11, 15, 29, 35, 42), 7
        );

        service = new LottoCheckService(winning);
    }

    private Lotto lottoOf(Integer... nums) {
        return new Lotto(List.of(nums));
    }

    @Test
    void 구매갯수_8장중_5등_1장당첨_나머지_꽝_테스트_및_수익률_체크() {
        List<Lotto> tickets = List.of(
                lottoOf(3, 11, 15, 1, 2, 9),
                lottoOf(1, 2, 4, 5, 6, 7),
                lottoOf(1, 2, 4, 5, 6, 8),
                lottoOf(1, 2, 4, 5, 6, 9),
                lottoOf(1, 2, 4, 5, 6, 10),
                lottoOf(1, 2, 4, 5, 6, 12),
                lottoOf(1, 2, 4, 5, 6, 13),
                lottoOf(1, 2, 4, 5, 6, 14)
        );

        int totalPrice = 8000;

        LottoResultDTO result = service.getResult(tickets, totalPrice);

        Map<Rank, Long> counts = result.rankCounts();
        assertThat(counts.getOrDefault(Rank.FIFTH, 0L)).isEqualTo(1L);
        assertThat(counts.getOrDefault(Rank.FOURTH, 0L)).isEqualTo(0L);
        assertThat(counts.getOrDefault(Rank.THIRD, 0L)).isEqualTo(0L);
        assertThat(counts.getOrDefault(Rank.SECOND, 0L)).isEqualTo(0L);
        assertThat(counts.getOrDefault(Rank.FIRST, 0L)).isEqualTo(0L);

        assertThat(result.profitRate()).isEqualTo(62.5);
    }
}

