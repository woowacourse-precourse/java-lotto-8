package lotto.domain;

public class Money {
    int lottoPrice = 1000;
    int amount;

    public Money(int amount) {
        validate(amount);
        this.amount = amount;
    }

    public int amount() {
        return amount;
    }

    public int lottoPrice() {
        return lottoPrice;
    }

    private void validate(int amount) {
        if (amount < lottoPrice) {
            throw new IllegalArgumentException("[ERROR] 로또는 최소 1000원부터입니다.");
        }
        if (amount % lottoPrice != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1000원 단위입니다.");
        }
    }
}
