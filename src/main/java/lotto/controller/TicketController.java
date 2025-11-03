package lotto.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lotto.domain.Constants;
import lotto.util.RandomNumberGenerator;
import lotto.domain.Result;
import lotto.domain.Ticket;
import lotto.view.TicketView;

public class TicketController {

    private TicketView ticketView = new TicketView();

    public TicketController() {
    }

    public Ticket issueTicket(int i, int min, int max, int n) {
        return new Ticket(i, RandomNumberGenerator.pickTicketNumbers(min, max, n));
    }

    public List<Ticket> issueTickets (int ticketCount, int min, int max, int n) {
        List<Ticket> tickets = new ArrayList<>();

        for (int i = 0; i < ticketCount; i++) {
            Ticket ticket = issueTicket(i, min, max, n);
            updateTicketView(ticket);
            tickets.add(ticket);
        }
        return tickets;
    }

    public void checkTicket(List<Integer> winningCombo, Ticket ticket) {
        Set<Integer> winningSet = new HashSet<>(winningCombo);
        int matchingCount = 0;

        for (Integer number : ticket.getNumbers()) {
            if (winningSet.contains(number)) {
                matchingCount++;
            }
        }
        ticket.setMatchingCount(matchingCount);
    }

    public void checkTickets(List<Integer> winningCombo, int bonusNumber, List<Ticket> tickets) {
        for (Ticket ticket: tickets) {
            checkTicket(winningCombo,ticket);
            checkTicketBonus(bonusNumber, ticket);

        }
    }

    public void checkTicketBonus(int bonusNumber, Ticket ticket) {
        Set<Integer> ticketSet = new HashSet<>(ticket.getNumbers());
        int bonusMatch = 0;
        if (ticketSet.contains(bonusNumber)) {
           bonusMatch = 1;
            }
        ticket.setBonusMatch(bonusMatch);
    }

    public void setRanks (List<Ticket> tickets){
        for (Ticket ticket: tickets){
            setRank(ticket);
        }
    }
    public void setRank (Ticket ticket) {
        ticket.setRank(calcRank(ticket.getMatchingCount(),ticket.getBonusMatch()));
    }

    public String calcRank(int lottoMatch, int bonusMatch){
        String rank = "NONE";
        if(lottoMatch == 6) {
            rank = "SIX";
        }
        if(lottoMatch == 5 && bonusMatch == 1){
            rank = "FIVE_BONUS";
        }
        if(lottoMatch == 5 && bonusMatch == 0){
            rank = "FIVE";
        }
        if(lottoMatch == 4) {
            rank = "FOUR";
        }
        if(lottoMatch == 3){
            rank = "THREE";
        }
    return rank;
    }

    public int countRank (List<Ticket> tickets, String rank) {
        int rankCountInt =0;
        for (Ticket ticket: tickets) {
            if (ticket.getRank().equals(rank)) {
                rankCountInt++;
            }
        }
        return rankCountInt;
    }

    public Map<Result, Integer> setRankCounts (List<Ticket> tickets) {
        Map<Result,Integer> rankCount = new EnumMap<>(Result.class);
        for (Result result: Result.values()){
                rankCount.put(result,countRank(tickets,result.name()));
        }
        return rankCount;
    }

        public void setAmounts (List<Ticket> tickets){
        for (Ticket ticket: tickets){
            setAmount(ticket);

        }
    }
    public void setAmount (Ticket ticket) {
        ticket.setAmount(calcAmount(ticket.getRank()));

    }

    public int calcAmount(String rank){
        int amount = 0;
        if(rank.equals("SIX")) {
            amount = Constants.Lotto1stPrize ;
        }
        if(rank.equals("FIVE_BONUS")){
            amount = Constants.Lotto2ndPrize ;
        }
        if(rank.equals("FIVE")){
            amount = Constants.Lotto3rdPrize ;
        }
        if(rank.equals("FOUR")) {
            amount = Constants.Lotto4thPrize ;
        }
        if(rank.equals("THREE")){
            amount = Constants.Lotto5thPrize ;
        }
        return amount;
    }

    public int calcTotalAmounts (List<Ticket> tickets){
        int totalAmount = 0;
        for (Ticket ticket: tickets){
            totalAmount += (ticket.getAmount());
        }
        return totalAmount;
    }

    public BigDecimal calcProfitRate (int totalAmount, int spend){
       BigDecimal profitRate = new BigDecimal(String.valueOf((double)totalAmount/(double)spend * 100));
       return profitRate.setScale(1, RoundingMode.HALF_UP);
    }


    public void updateTicketView(Ticket ticket) {
        ticketView.printTicketDetails(ticket);
    }
}
