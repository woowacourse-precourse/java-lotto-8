package lotto.model;

public class Amount {
    private final int lottoCount;
    private final int amount;

    public Amount(int amount) {
        validateMoney(amount);
        this.amount = amount;
        this.lottoCount = (amount / 1000);
    }

    private void validateMoney(int amount) {
        if (amount < 0 || amount > 1000000) {
            throw new IllegalArgumentException("구입 금액은 0~10만원 사이의 숫자만 입력 가능합니다.");
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("로또 1장의 가격은 1000원입니다.(1,000원단위 입력)");
        }
    }

    public int getIssue() {
        return this.lottoCount;
    }

    public int getAmount() {
        return this.amount;
    }
}
