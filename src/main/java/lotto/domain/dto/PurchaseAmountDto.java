package lotto.domain.dto;

public class PurchaseAmountDto {

    private final int amount;
    private final int count;

    public PurchaseAmountDto(int amount) {
        this.amount = amount;
        this.count = amount / 1000;
    }

    public int getAmount() {
        return this.amount;
    }

    public int getCount() {
        return this.count;
    }

}
