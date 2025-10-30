package lotto.strategy;

public class TestStrategy implements InputStrategy {

    private final String purchaseAmount;
    private final String winningNumbers;
    private final String bonusNumber;


    public TestStrategy(String purchaseAmount, String winningNumbers, String bonusNumber) {
        this.purchaseAmount = purchaseAmount;
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    @Override
    public String getPurchaseAmount() {
        return purchaseAmount;
    }

    @Override
    public String getWinningNumbers() {
        return winningNumbers;
    }

    @Override
    public String getBonusNumber() {
        return bonusNumber;
    }
}
