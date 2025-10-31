package lotto.domain;

public class Wallet {

    private final Money initialInvestment;

    private Money currentBalance;

    public Wallet(Money initialInvestment) {
        if (initialInvestment == null) {
            throw new NullPointerException("[ERROR] 초기 투자금은 null 일 수 없습니다");
        }
        this.initialInvestment = initialInvestment;
        this.currentBalance = initialInvestment;
    }

    public void spend(int purchaseCount) {
        Money lottoPrice = new Money(1_000L);
        Money purchaseCost = lottoPrice.multiply(purchaseCount);

        if (this.currentBalance.getAmount().compareTo(purchaseCost.getAmount()) < 0) {
            throw new IllegalStateException("잔액이 부족합니다");
        }

        Money newBalance = this.currentBalance.subtract(purchaseCost);

        this.currentBalance = newBalance;
    }

    public int getPurchaseCount() {
        return (int) this.initialInvestment.divide(1_000L);
    }

    public Money getInitialInvestment() {
        return this.initialInvestment;
    }
}
