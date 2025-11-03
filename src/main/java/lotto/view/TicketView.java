package lotto.view;


import lotto.domain.Ticket;

public class TicketView {

    public void printTicketDetails(Ticket ticket) {
            System.out.println(ticket.getNumbers().toString()+" ");
    }
}
