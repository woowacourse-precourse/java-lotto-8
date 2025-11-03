package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.Lotto;
import lotto.controller.Controller;
import lotto.controller.TicketController;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;


class TicketTest {


        TicketController ticketController = new TicketController();
        List<Ticket> tickets = ticketController.issueTickets(10,1,45,6);

        @Test
        void ticketCountTest() {
            assertThat(tickets.size()).isEqualTo(10);
        }

        @Test
        void ticketNumberUnique() {
            for(Ticket ticket: tickets){
                Set<Integer> distinctNumbers = ticket.getNumbers().stream().collect(Collectors.toSet());
            assertThat( distinctNumbers.size()).isEqualTo(ticket.getNumbers().size());
            }



    }




}
