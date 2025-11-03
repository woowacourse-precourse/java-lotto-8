package lotto.model;

/**
 * 로또 구입금액을 나타냅니다.
 * <p>
 * 이 클래스는 생성 시점에 구입금액이 0보다 크고 1000원 단위인지 검증하며, 구입한 티켓의 수를 계산하는 기능을 제공합니다.
 */
public class Amount {

    private final int ticketPrice = 1000;

    private final int amount;

    /**
     * Amount 객체를 생성합니다.
     * <p>
     * 생성 시점에 입력된 금액의 유효성을 검증합니다.
     *
     * @param amount 구입금액.
     * @throws IllegalArgumentException 구입금액이 유효하지 않을 경우.
     */
    public Amount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    /**
     * 구입금액의 유효성을 검증합니다.
     * <p>
     *
     * @param amount 검증할 구입금액.
     * @throws IllegalArgumentException 0 이하이거나 1000원 단위가 아닐 경우.
     */
    private void validate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 0보다 커야 합니다.");
        }

        if (amount % ticketPrice != 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 1000원 단위여야 합니다.");
        }
    }

    public int getAmount() {
        return amount;
    }

    /**
     * 구입금액으로 구매 가능한 로또의 총 갯수를 반환합니다.
     *
     * @return 계산된 티켓 개수.
     */
    public int getTicketCount() {
        return amount / ticketPrice;
    }
}
