package lotto.application.service;

import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningStatistic;
import lotto.application.port.outbound.LottoNumberGenerator;
import lotto.application.port.outbound.Provider;
import lotto.domain.common.PurchaseMoney;
import lotto.domain.lotto.*;
import lotto.interfaces.adapter.outbound.WinningPlaceMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;


class LottoServiceTest {
    private static final List<Integer> WINNING_NUMBERS = List.of(1, 2, 3, 4, 5, 6);
    private static final int BONUS_NUMBER = 7;
    private static final List<List<Integer>> FIXED_LOTTO_NUMBERS = List.of(
            List.of(8, 12, 23, 41, 42, 43), List.of(3, 5, 11, 16, 32, 38),
            List.of(7, 11, 16, 35, 36, 44), List.of(1, 8, 11, 31, 41, 42),
            List.of(13, 14, 16, 38, 42, 45), List.of(7, 11, 30, 40, 42, 43),
            List.of(2, 13, 22, 32, 38, 45), List.of(1, 3, 5, 14, 22, 45));
    private LottoUseCase lottoUseCase;
    private FixedLottoGenerator fixedLottoGenerator;
    private LottoTicketsFactory lottoTicketsFactory;
    private LottoPorts lottoPorts;

    @BeforeEach
    void init() {
        fixedLottoGenerator = new FixedLottoGenerator(FIXED_LOTTO_NUMBERS);
        lottoTicketsFactory = new LottoTicketsFactory(fixedLottoGenerator);
        lottoPorts = new LottoPorts(new MockPurchaseProvider(), new MockLottoTicket(), new MockWinningLottoProvider());
        lottoUseCase = new LottoService(lottoPorts, lottoTicketsFactory);
    }

    @Test
    @DisplayName("구입 가능 금액 테스트")
    void 구입_가능_금액_테스트() {
        // give
        long purchaseAbleLottoCount = lottoUseCase.calculatePurchaseAbleLottoCount(8000);

        // when && then
        assertThat(purchaseAbleLottoCount).isEqualTo(8);
    }

    @Test
    @DisplayName("로또 티켓 생성 테스트")
    void 로또_티켓_생성_테스트() {
        // give
        long purchaseAbleLottoCount = lottoUseCase.calculatePurchaseAbleLottoCount(8000);

        // when
        List<LottoRow> lottoTickets = lottoUseCase.createLottoTickets(purchaseAbleLottoCount);

        // then
        assertThat(lottoTickets).isNotNull();
        assertThat(lottoTickets)
                .extracting(LottoRow::numbers)
                .contains(
                        List.of(8, 12, 23, 41, 42, 43), List.of(3, 5, 11, 16, 32, 38),
                        List.of(7, 11, 16, 35, 36, 44), List.of(1, 8, 11, 31, 41, 42),
                        List.of(13, 14, 16, 38, 42, 45), List.of(7, 11, 30, 40, 42, 43),
                        List.of(2, 13, 22, 32, 38, 45), List.of(1, 3, 5, 14, 22, 45)
                );

    }

    @Test
    @DisplayName("최종 결과 테스트")
    void 최종_결과_테스트() {
        // give
        long purchaseAbleLottoCount = lottoUseCase.calculatePurchaseAbleLottoCount(8000);
        lottoUseCase.createLottoTickets(purchaseAbleLottoCount);
        lottoUseCase.registerWinningLotto(WINNING_NUMBERS);
        lottoUseCase.registerBonusNumber(BONUS_NUMBER);


        // when
        Result compute = lottoUseCase.compute();
        BigDecimal profit = compute.totalAmountPercentage();
        List<WinningStatistic> winningStatistics = compute.winningStatistics();


        // then
        assertThat(compute).isNotNull();
        assertThat(output(winningStatistics)).contains("3개 일치 (5,000원) - 1개", "4개 일치 (50,000원) - 0개",
                "5개 일치 (1,500,000원) - 0개", "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                "6개 일치 (2,000,000,000원) - 0개");
        assertThat(profit.compareTo(new BigDecimal("62.5")) == 0).isTrue();
    }

    private static String output(List<WinningStatistic> winningStatistics) {
        return String.join(" ", winningStatistics.stream()
                .map(winningStatistic ->
                        WinningPlaceMessage.findByCode(winningStatistic.code()).concat(" - ")
                                .concat(String.valueOf(winningStatistic.quantity()))
                                .concat("개"))
                .map(String::trim)
                .toList());
    }

    private static final class MockPurchaseProvider implements Provider<PurchaseMoney> {
        private PurchaseMoney purchaseMoney;

        @Override
        public void save(PurchaseMoney purchaseMoney) {
            this.purchaseMoney = purchaseMoney;
        }

        @Override
        public Optional<PurchaseMoney> get() {
            return Optional.ofNullable(purchaseMoney);
        }
    }

    private static final class MockLottoTicket implements Provider<LottoTickets> {
        private LottoTickets lottoTickets;

        @Override
        public void save(LottoTickets lottoTickets) {
            this.lottoTickets = lottoTickets;
        }

        @Override
        public Optional<LottoTickets> get() {
            return Optional.ofNullable(lottoTickets);
        }
    }

    private static final class MockWinningLottoProvider implements Provider<WinningLotto> {
        private WinningLotto winningLotto;

        @Override
        public void save(WinningLotto winningLotto) {
            this.winningLotto = winningLotto;
        }

        @Override
        public Optional<WinningLotto> get() {
            return Optional.ofNullable(winningLotto);
        }
    }

    private static final class FixedLottoGenerator implements LottoNumberGenerator {
        private final List<List<Integer>> fixedNumbers;
        private final int size;
        private int index = 0;


        private FixedLottoGenerator(List<List<Integer>> fixedNumbers) {
            this.fixedNumbers = fixedNumbers;
            this.size = fixedNumbers.size();
        }

        @Override
        public List<Integer> generate() {
            return fixedNumbers.get((index++) % size);
        }
    }
}
