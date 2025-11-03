package lotto.domain;

public class PurchaseAmount {
    public static final int UNIT = 1_000;
    private final int amount;


    public PurchaseAmount(String raw) {
        this.amount = parse(raw);
        validate(amount);
    }


    private int parse(String raw) {
        try { return Integer.parseInt(raw.trim()); }
        catch (Exception e) { throw new IllegalArgumentException("[ERROR] 구입 금액은 정수여야 합니다."); }
    }


    private void validate(int won) {
        if (won < UNIT) throw new IllegalArgumentException("[ERROR] 최소 구입 금액은 1,000원입니다.");
        if (won % UNIT != 0) throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }


    public int amount() { return amount; }
    public int quantity() { return amount / UNIT; }
}