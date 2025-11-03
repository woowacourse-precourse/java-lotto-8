package lotto.exception;

public class InsufficientAmountException extends IllegalArgumentException {

    private final int lottoPrice;

    public InsufficientAmountException(int lottoPrice) {
        this.lottoPrice = lottoPrice;
    }

    public int getLottoPrice() {
        return lottoPrice;
    }
}
