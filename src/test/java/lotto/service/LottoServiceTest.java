package lotto.service;

import lotto.model.BonusNumber;
import lotto.model.PurchaseAmount;
import lotto.model.Rank;
import lotto.model.lottonumber.Lotto;
import lotto.model.lottonumber.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class LottoServiceTest {
    @Test
    @DisplayName("구매 개수만큼 로또를 발행한다")
    void success_issueTicketTest() {
        // given
        PurchaseAmount purchaseAmount = PurchaseAmount.of(1000);
        LottoService lottoService = new LottoService();
        // when
        List<Lotto> tickets = lottoService.issueTickets(purchaseAmount);

        // then
        assertThat(tickets.size()).isEqualTo(purchaseAmount.calculateLottoAmount());
    }

    @Test
    @DisplayName("사용자의 로또들이 무슨 랭크에 속해있는지 계산한다")
    void success_calculateRankTest() {
        // given
        Lotto winningTicket = Lotto.of(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = BonusNumber.of(7);
        WinningLotto winningLotto = WinningLotto.of(winningTicket, bonusNumber);

        List<Lotto> userTickets = List.of(
                Lotto.of(List.of(1, 2, 3, 4, 5, 6))
                , Lotto.of(List.of(1, 2, 3, 4, 5, 7))
                , Lotto.of(List.of(1, 2, 3, 4, 5, 8))
                , Lotto.of(List.of(1, 2, 3, 4, 10, 11))
                , Lotto.of(List.of(1, 2, 3, 9, 10, 11)));
        LottoService lottoService = new LottoService();

        // when
        List<Rank> ranks = lottoService.calculateRanks(userTickets, winningLotto);

        // then
        assertThat(ranks).containsExactly(
                Rank.FIRST,
                Rank.SECOND,
                Rank.THIRD,
                Rank.FOURTH,
                Rank.FIFTH
        );
    }

    @Test
    @DisplayName("로또 수익률을 정확히 계산한다")
    void success_calculateRateOfReturnTest() {
        List<Rank> ranks = List.of(
                Rank.FIFTH, Rank.NONE, Rank.NONE, Rank.NONE, Rank.NONE
        );

        LottoService lottoService = new LottoService();
        double rateOfReturn = lottoService.calculateRateOfReturn(ranks);

        // then
        assertThat(rateOfReturn).isCloseTo(100.0, within(0.01));
    }

    @Test
    @DisplayName("로또 수익률 계산 시 수익이 없을 경우")
    void zeroRateOfReturnTest() {
        // given
        List<Rank> ranks = List.of(
                Rank.NONE, Rank.NONE, Rank.NONE
        );
        LottoService lottoService = new LottoService();

        // when
        double rateOfReturn = lottoService.calculateRateOfReturn(ranks);

        // then
        assertThat(rateOfReturn).isEqualTo(0.0);
    }
}