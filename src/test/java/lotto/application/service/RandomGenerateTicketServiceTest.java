package lotto.application.service;

import lotto.application.port.inbound.GenerateTicketUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.outbound.LottoNumberGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RandomGenerateTicketServiceTest {
    private static final List<List<Integer>> FIXED_LOTTO_NUMBERS = List.of(
            List.of(8, 12, 23, 41, 42, 43), List.of(3, 5, 11, 16, 32, 38),
            List.of(7, 11, 16, 35, 36, 44), List.of(1, 8, 11, 31, 41, 42),
            List.of(13, 14, 16, 38, 42, 45), List.of(7, 11, 30, 40, 42, 43),
            List.of(2, 13, 22, 32, 38, 45), List.of(1, 3, 5, 14, 22, 45));
    private GenerateTicketUseCase generateTicketUseCase;

    @BeforeEach
    void init() {
        LottoNumberGenerator fixedNumberGenerator = new FixedLottoGenerator(FIXED_LOTTO_NUMBERS);
        LottoTicketsFactory factory = new LottoTicketsFactory(fixedNumberGenerator);
        generateTicketUseCase = new RandomGenerateTicketService(factory);
    }

    @Test
    @DisplayName("구입 금액에 따른 티켓 출력 테스트")
    void 구입_금액에_따른_티켓_출력_테스트() {
        // give
        long purchaseAbleLottoCount = 8;

        // when
        List<LottoRow> lottoRows = generateTicketUseCase.createLottoTickets(purchaseAbleLottoCount);

        // then

        List<List<Integer>> lottoTickets = lottoRows.stream()
                .map(LottoRow::numbers)
                .toList();

        assertThat(lottoTickets).isEqualTo(FIXED_LOTTO_NUMBERS);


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
