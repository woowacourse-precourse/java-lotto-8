package lotto.service;

import lotto.domain.Bonus;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultServiceTest {
    private LottoResultService lottoResultService;

    @BeforeEach
    void setUp() {
        lottoResultService = new LottoResultService();
    }

    @Test
    void 로또_결과를_계산할_수_있다() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        assertThat(result).isNotNull();
    }

    @Test
    void 일등_당첨() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(1);
    }

    @Test
    void 이등_당첨() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        assertThat(result.getCountByRank(Rank.SECOND)).isEqualTo(1);
    }

    @Test
    void 삼등_당첨() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 8))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        assertThat(result.getCountByRank(Rank.THIRD)).isEqualTo(1);
    }

    @Test
    void 사등_당첨() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 8, 9))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        assertThat(result.getCountByRank(Rank.FOURTH)).isEqualTo(1);
    }

    @Test
    void 오등_당첨() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 8, 9, 10))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        assertThat(result.getCountByRank(Rank.FIFTH)).isEqualTo(1);
    }

    @Test
    void 여러_로또의_결과를_한번에_계산할_수_있다() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),
                new Lotto(List.of(1, 2, 8, 9, 10, 11))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.SECOND)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.THIRD)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.FIFTH)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.MISS)).isEqualTo(1);
    }

    @Test
    void 수익률을_계산할_수_있다() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 8, 9, 10))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        // 5000원 당첨 / 1000원 구입 * 100 = 500%
        assertThat(result.getInterestRate()).isEqualTo(500.0);
    }

    @Test
    void 아무것도_당첨되지_않았을_경우_수익률은_0이다() {
        LottoTickets lottoTickets = new LottoTickets(List.of(
                new Lotto(List.of(8, 9, 10, 11, 12, 13))
        ));
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Bonus(7)
        );

        LottoResult result = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);

        assertThat(result.getInterestRate()).isEqualTo(0.0);
    }
}
