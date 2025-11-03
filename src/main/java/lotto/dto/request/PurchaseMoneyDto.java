package lotto.dto.request;

public record PurchaseMoneyDto(
    String purchaseMoney
) {
    public static PurchaseMoneyDto from(String purchaseMoney) {
        return new PurchaseMoneyDto(purchaseMoney);
    }
}
