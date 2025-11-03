package lotto.model;

public class LottoResult {
    private int first;
    private int second;
    private int third;
    private int fourth;
    private int fifth;
    private final int purchaseCount;

    public LottoResult(int purchaseCount) {
        this.purchaseCount = purchaseCount;
    }

    public void incrementFirst() { first++; }
    public void incrementSecond() { second++; }
    public void incrementThird() { third++; }
    public void incrementFourth() { fourth++; }
    public void incrementFifth() { fifth++; }

    public int getFirst() { return first; }
    public int getSecond() { return second; }
    public int getThird() { return third; }
    public int getFourth() { return fourth; }
    public int getFifth() { return fifth; }

    public int totalPrize() {
        return fifth * 5_000 + fourth * 50_000 + third * 1_500_000 + second * 30_000_000 + first * 2_000_000_000;
    }

    public double yieldPercent() {
        int totalSpent = purchaseCount * 1000;
        if (totalSpent == 0) return 0.0;
        return (double) totalPrize() / totalSpent * 100;
    }
}
