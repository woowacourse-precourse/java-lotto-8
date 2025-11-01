package lotto.Model;

public class LottoResult {

    private int firstPrize = 0; // 6개 번호 일치.
    private int secondPrize = 0; // 5개 번호 + 보너스 번호 일치.
    private int thirdPrize = 0; // 5개 번호 일치.
    private int fourthPrize = 0; // 4개 번호 일치.
    private int fifthPrize = 0; // 3개 번호 일치.

    private final int firstPrizeMoney = 2000000000;
    private final int secondPrizeMoney = 30000000;
    private final int thirdPrizeMoney = 1500000;
    private final int fourthPrizeMoney = 50000;
    private final int fifthPrizeMoney = 5000;

    public void setFirstPrize(){
        firstPrize++;
    }

    public void setSecondPrize(){
        secondPrize++;
    }

    public void setThirdPrize(){
        thirdPrize++;
    }

    public void setFourthPrize(){
        fourthPrize++;
    }

    public void setFifthPrize(){
        fifthPrize++;
    }

    public int getFirstPrize(){
        return this.firstPrize;
    }

    public int getSecondPrize() {
        return secondPrize;
    }

    public int getThirdPrize() {
        return thirdPrize;
    }

    public int getFourthPrize(){
        return fourthPrize;
    }

    public int getFifthPrize(){
        return fifthPrize;
    }

    public String calculateProfitRate(int lottoPrice){
        int sumOfPrizeMoney = firstPrize * firstPrizeMoney
                                + secondPrize * secondPrizeMoney
                                + thirdPrize * thirdPrizeMoney
                                + fourthPrize * fourthPrizeMoney
                                + fifthPrize * fifthPrizeMoney;
        double profitRate = (double) sumOfPrizeMoney / lottoPrice * 100;

        return roundProfitRate(profitRate);
    }

    private String roundProfitRate(double profitRate){
        return String.format("%.1f", profitRate);
    }
}
