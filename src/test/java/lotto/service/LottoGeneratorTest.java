package lotto.service;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.Money;
import lotto.domain.LottoNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;

public class LottoGeneratorTest extends NsTest {
    @ParameterizedTest
    @ValueSource(ints = {1_000, 4_000, 12_000})
    void 구입_금액만큼_로또_티켓을_생성한다(int validAmount) {
        Money purchaseAmount = new Money(validAmount);
        LottoGenerator lottoGenerator = new LottoGenerator();
        int expectedCount = purchaseAmount.calculateLottoCount();

        LottoTickets tickets = lottoGenerator.generate(purchaseAmount);

        assertThat(tickets.size()).isEqualTo(expectedCount);
    }

    @Test
    void 랜덤_값이_올바른_LottoNumber로_변환된다() {
        LottoGenerator lottoGenerator = new LottoGenerator();

        Money purchaseAmount = new Money(1_000);
        List<Integer> expectedNumbers = List.of(1, 2, 3, 4, 5, 6);

        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    LottoTickets tickets = lottoGenerator.generate(purchaseAmount);

                    Lotto firstTicket = tickets.getTickets().getFirst();
                    assertThat(firstTicket.getNumbers())
                            .map(LottoNumber::number)
                            .containsExactlyElementsOf(expectedNumbers);
                },
                expectedNumbers
        );
    }

    @Override
    protected void runMain() { }
}
