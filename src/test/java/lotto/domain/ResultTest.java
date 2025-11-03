package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;
import lotto.controller.TicketController;
import org.junit.jupiter.api.Test;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.domain.Constants;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;


class ResultTest {

    @Test
    void rankCountTest() {
        TicketController ticketController = new TicketController();
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Input input = new Input();
        input.setSpend("8000");
        input.setBonusNumber("7", lotto);
        List<Ticket> tickets = new ArrayList<>();
        tickets.add(new Ticket(0, List.of(1, 2, 3, 4, 5, 6)));
        tickets.add(new Ticket(1, List.of(1, 2, 3, 4, 5, 7)));
        tickets.add(new Ticket(2, List.of(1, 2, 3, 4, 5, 8)));
        tickets.add(new Ticket(3, List.of(1, 2, 3, 4, 8, 9)));
        tickets.add(new Ticket(4, List.of(1, 2, 3, 8, 9, 10)));
        tickets.add(new Ticket(5, List.of(1, 2, 8, 9, 10, 11)));
        tickets.add(new Ticket(6, List.of(1, 8, 9, 10, 11, 12)));
        tickets.add(new Ticket(7, List.of(8, 9, 10, 11, 12, 13)));
        ticketController.checkTickets(lotto.getLottoNumbers(),input.getBonus(),tickets);
        ticketController.setRanks(tickets);

        assertThat(ticketController.countRank(tickets, "THREE")).isEqualTo(1);
        assertThat(ticketController.countRank(tickets, "FOUR")).isEqualTo(1);
        assertThat(ticketController.countRank(tickets, "FIVE")).isEqualTo(1);
        assertThat(ticketController.countRank(tickets, "FIVE_BONUS")).isEqualTo(1);
        assertThat(ticketController.countRank(tickets, "SIX")).isEqualTo(1);

    }

    @Test

    void rankTotalAmountTest() {
        TicketController ticketController = new TicketController();
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Input input = new Input();
        input.setSpend("8000");
        input.setBonusNumber("7", lotto);
        List<Ticket> tickets = new ArrayList<>();
        tickets.add(new Ticket(0, List.of(1, 2, 3, 4, 5, 6)));
        tickets.add(new Ticket(1, List.of(1, 2, 3, 4, 5, 7)));
        tickets.add(new Ticket(2, List.of(1, 2, 3, 4, 5, 8)));
        tickets.add(new Ticket(3, List.of(1, 2, 3, 4, 8, 9)));
        tickets.add(new Ticket(4, List.of(1, 2, 3, 8, 9, 10)));
        tickets.add(new Ticket(5, List.of(1, 2, 8, 9, 10, 11)));
        tickets.add(new Ticket(6, List.of(1, 8, 9, 10, 11, 12)));
        tickets.add(new Ticket(7, List.of(8, 9, 10, 11, 12, 13)));
        ticketController.checkTickets(lotto.getLottoNumbers(),input.getBonus(),tickets);
        ticketController.setRanks(tickets);
        ticketController.setAmounts(tickets);

        assertThat(ticketController.calcTotalAmounts(tickets)).isEqualTo(5000+50000+1500000+30000000+2000000000);

    }
 @Test
    void rankProfitRateTest() {
        TicketController ticketController = new TicketController();
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Input input = new Input();
        input.setSpend("8000");
        input.setBonusNumber("7", lotto);
        List<Ticket> tickets = new ArrayList<>();
        tickets.add(new Ticket(0, List.of(1, 2, 3, 4, 5, 6)));
        tickets.add(new Ticket(1, List.of(1, 2, 3, 4, 5, 7)));
        tickets.add(new Ticket(2, List.of(1, 2, 3, 4, 5, 8)));
        tickets.add(new Ticket(3, List.of(1, 2, 3, 4, 8, 9)));
        tickets.add(new Ticket(4, List.of(1, 2, 3, 8, 9, 10)));
        tickets.add(new Ticket(5, List.of(1, 2, 8, 9, 10, 11)));
        tickets.add(new Ticket(6, List.of(1, 8, 9, 10, 11, 12)));
        tickets.add(new Ticket(7, List.of(8, 9, 10, 11, 12, 13)));
        ticketController.checkTickets(lotto.getLottoNumbers(),input.getBonus(),tickets);
        ticketController.setRanks(tickets);
        ticketController.setAmounts(tickets);
        int total = ticketController.calcTotalAmounts(tickets);
        BigDecimal exp = new BigDecimal(String.valueOf((double)(5000+50000+1500000+30000000+2000000000)/8000*100));
        assertThat(ticketController.calcProfitRate(total, input.getSpend())).isEqualTo(exp.setScale(1, RoundingMode.HALF_UP));


    }
}
