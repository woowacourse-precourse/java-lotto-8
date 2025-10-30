package lotto.Model;

public class LottoResult {

    private int firstPrize = 0; // 6개 번호 일치.
    private int secondPrize = 0; // 5개 번호 + 보너스 번호 일치.
    private int thirdPrize = 0; // 5개 번호 일치.
    private int fourthPrize = 0; // 4개 번호 일치.
    private int fifthPrize = 0; // 3개 번호 일치.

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
}
