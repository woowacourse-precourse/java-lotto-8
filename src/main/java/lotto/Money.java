package lotto;

public class Money {
    private final Long initMoney;
    private Long currentMoney;
    static long DIVIDE_STANDARD = 1_000L;

    public Money(long initMoney) {
        validatePositiveInteger(initMoney);
        if (initMoney % DIVIDE_STANDARD != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
        this.initMoney = initMoney;
        this.currentMoney = initMoney;
    }

    private void validatePositiveInteger(long initMoney) {
        if (initMoney <= 0) throw new IllegalArgumentException("[ERROR] 돈은 0이하가 될 수 없습니다.");
    }

    public int getLottoBuyAvailableAmount() {
        return (int) (initMoney / DIVIDE_STANDARD);
    }

    public void addMoney(Money money) {
        currentMoney += money.getMoney();
    }

    public Long getMoney() {
        return currentMoney;
    }

    public Double getRateOfReturn() {
        if (currentMoney == 0) return 0.0;
        double roi = (double) (currentMoney - initMoney) / initMoney * 100;
        return Math.round(roi * 10.0) / 10.0;
    }
}
