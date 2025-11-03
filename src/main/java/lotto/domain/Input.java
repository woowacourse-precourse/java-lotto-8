package lotto.domain;


import java.util.List;
import lotto.Lotto;

public class Input {
    private int spend;
    private int bonusNumber;
    private int ticketCount;

    public Input(){}

    public void setSpend(String spendStr) {
        validateSpend(spendStr) ;
        this.spend = Integer.parseInt(spendStr);
    }

    public void setBonusNumber(String bonusNumberStr, Lotto lotto){
        validateBonusNumber(bonusNumberStr, lotto) ;
        this.bonusNumber = Integer.parseInt(bonusNumberStr);
    }

    public void setTicketCount(int ticketCount){
        this.ticketCount = ticketCount;
    }


    public int getSpend() {
        return spend;
    }

    public int getBonus() {
        return bonusNumber;
    }

    public int getTicketCount() {
        return ticketCount;
    }

    private void validateSpend(String spendStr) {
        try {
            Integer.parseInt(spendStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Constants.errorMessage1);
        }

        if (Integer.parseInt(spendStr.trim())<0){
            throw new IllegalArgumentException(Constants.errorMessage2);
        }

        if(Double.valueOf(spendStr) % Constants.ticketPrice != 0) {
            throw new IllegalArgumentException(
                    Constants.errorMessage3);
        }
    }

    private void validateBonusNumber(String bonusNumberStr, Lotto lotto) {
        try {
            Integer.parseInt(bonusNumberStr.trim());
        } catch (NumberFormatException e) {
                throw new IllegalArgumentException(Constants.errorMessage4);
            }

        if(lotto.getLottoNumbers().contains(Integer.valueOf(bonusNumberStr))) {
            throw new IllegalArgumentException(Constants.errorMessage5);
        }
    }



}
