package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.value.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest {

    @DisplayName("로또 1장을 발행한다")
    @Test
    void issueLotto() {
        LottoMachine lottoMachine = new LottoMachine();

        Lotto lotto = lottoMachine.issueLotto();

        assertThat(lotto).isNotNull();
        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @DisplayName("발행된 로또 번호는 1부터 45 사이이다")
    @Test
    void issueLottoWithValidRange() {
        LottoMachine lottoMachine = new LottoMachine();

        Lotto lotto = lottoMachine.issueLotto();
        List<Integer> numbers = lotto.getNumbers();

        assertThat(numbers).allMatch(number -> number >= 1 && number <= 45);
    }

    @DisplayName("발행된 로또 번호는 중복이 없다")
    @Test
    void issueLottoWithNoDuplicate() {
        LottoMachine lottoMachine = new LottoMachine();

        Lotto lotto = lottoMachine.issueLotto();
        List<Integer> numbers = lotto.getNumbers();

        assertThat(numbers).doesNotHaveDuplicates();
    }

    @DisplayName("금액에 맞게 여러 로또를 발행한다")
    @Test
    void issueMultipleLottos() {
        LottoMachine lottoMachine = new LottoMachine();
        Money money = new Money(5000);

        LottoTickets tickets = lottoMachine.issueMultipleLottos(money);

        assertThat(tickets.getCount()).isEqualTo(5);
    }

    @DisplayName("1000원으로 1장의 로또를 발행한다")
    @Test
    void issueMultipleLottosWithOneLotto() {
        LottoMachine lottoMachine = new LottoMachine();
        Money money = new Money(1000);

        LottoTickets tickets = lottoMachine.issueMultipleLottos(money);

        assertThat(tickets.getCount()).isEqualTo(1);
    }

    @DisplayName("8000원으로 8장의 로또를 발행한다")
    @Test
    void issueMultipleLottosWithEightLottos() {
        LottoMachine lottoMachine = new LottoMachine();
        Money money = new Money(8000);

        LottoTickets tickets = lottoMachine.issueMultipleLottos(money);

        assertThat(tickets.getCount()).isEqualTo(8);
    }

    @DisplayName("발행된 모든 로또는 유효한 번호를 가진다")
    @Test
    void issueMultipleLottosWithValidNumbers() {
        LottoMachine lottoMachine = new LottoMachine();
        Money money = new Money(3000);

        LottoTickets tickets = lottoMachine.issueMultipleLottos(money);
        List<Lotto> lottos = tickets.getTickets();

        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers()).hasSize(6);
            assertThat(lotto.getNumbers()).allMatch(number -> number >= 1 && number <= 45);
            assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
        }
    }

    @DisplayName("0원으로 로또를 발행하면 0장이 발행된다")
    @Test
    void issueMultipleLottosWithZeroMoney() {
        LottoMachine lottoMachine = new LottoMachine();
        Money money = new Money(0);

        LottoTickets tickets = lottoMachine.issueMultipleLottos(money);

        assertThat(tickets.getCount()).isEqualTo(0);
    }
}
