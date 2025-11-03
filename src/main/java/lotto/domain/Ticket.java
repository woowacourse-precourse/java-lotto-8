package lotto.domain;

import java.util.List;

public class Ticket {
    private final int play;
    private String rank;
    private int matchingCount;
    private int bonusMatch;
    private final List<Integer> numbers;
    private int amount;

    public Ticket(int play, List<Integer> numbers) {
        this.play = play;
        this.numbers = numbers;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public void setMatchingCount(int matchingCount) {
        this.matchingCount = matchingCount;
    }

    public void setBonusMatch(int bonusMatch) {
        this.bonusMatch= bonusMatch;
    }

    public void setAmount(int amount){
        this.amount = amount;
    }

    public int  getPlay() {
        return play;
    }

    public String getRank() {
        return rank;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int  getMatchingCount() {
        return matchingCount;
    }

    public int  getBonusMatch() {
        return bonusMatch;
    }

    public int getAmount() {
        return amount;
    }





}
