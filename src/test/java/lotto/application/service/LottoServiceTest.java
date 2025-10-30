package lotto.application.service;

import lotto.application.port.inbound.LottoTicketsUseCase;
import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.PurchaseMoneyUseCase;
import lotto.application.port.inbound.WinningLottoUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningStatistic;
import lotto.domain.common.Money;
import lotto.domain.common.PurchaseMoney;
import lotto.domain.lotto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;


class LottoServiceTest {
    private LottoUseCase lottoUseCase;

    @BeforeEach
    void init() {
        lottoUseCase = new LottoService(new MockLottoTicketsUseCase(), new MockPurchaseMoneyUseCase(), new MockWinningLottoUseCase());
    }

    @Test
    @DisplayName("최종 결과 테스트")
    void 최종_결과_테스트() {
        // give
        Result compute = lottoUseCase.compute();

        // when
        BigDecimal profit = compute.totalAmountPercentage();
        List<WinningStatistic> winningStatistics = compute.winningStatistics();


        // then
        assertThat(output(winningStatistics)).contains("3개 일치 (5,000원) - 1개", "4개 일치 (50,000원) - 0개",
                        "5개 일치 (1,500,000원) - 0개", "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                        "6개 일치 (2,000,000,000원) - 0개");

        assertThat(profit.compareTo(new BigDecimal("62.5")) == 0).isTrue();
    }

    private static String output(List<WinningStatistic> winningStatistics) {
        return String.join(" ", winningStatistics.stream()
                .map(winningStatistic ->
                        winningStatistic.message().concat(" - ")
                                .concat(String.valueOf(winningStatistic.quantity()))
                                .concat("개"))
                .map(String::trim)
                .toList());
    }

    private static final class MockPurchaseMoneyUseCase implements PurchaseMoneyUseCase {

        @Override
        public void registerPurchaseMoney(long money) {

        }

        @Override
        public long calculatePurchaseAbleLottoCount() {
            return 0;
        }

        @Override
        public BigDecimal calculateProfit(Money other) {
            Money money = Money.from(BigDecimal.valueOf(8000));
            return new PurchaseMoney(money).calculateProfit(other).value();
        }
    }

    private static final class MockLottoTicketsUseCase implements LottoTicketsUseCase {
        @Override
        public void registerLottoTickets(long purchaseAbleLottoTicketCount) {

        }

        @Override
        public List<LottoRow> crateLottoRow() {
            return List.of();
        }

        @Override
        public LottoTickets getLottoTickets() {
            return new LottoTickets(createLottoTicket(
                    t(8, 12, 23, 41, 42, 43), t(3, 5, 11, 16, 32, 38),
                    t(7, 11, 16, 35, 36, 44), t(1, 8, 11, 31, 41, 42),
                    t(13, 14, 16, 38, 42, 45), t(7, 11, 30, 40, 42, 43),
                    t(2, 13, 22, 32, 38, 45), t(1, 3, 5, 14, 22, 45)
            ));
        }

        private static Lotto t(int... args) {
            return Arrays.stream(args).boxed()
                    .collect(Collectors.collectingAndThen(Collectors.toList(), Lotto::new));
        }

        private static List<LottoTicket> createLottoTicket(Lotto... args) {
            return Arrays.stream(args).map(LottoTicket::new).toList();
        }
    }

    private static final class MockWinningLottoUseCase implements WinningLottoUseCase {

        @Override
        public void registerWinningLotto(List<Integer> numbers) {

        }

        @Override
        public void registerBonusNumber(int bonusNumberValue) {

        }

        @Override
        public WinningLotto getWinningLotto() {
            return WinningLotto.of(List.of(1, 2, 3, 4, 5, 6)).with(new BonusNumber(7));
        }
    }
}
