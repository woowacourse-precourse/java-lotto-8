package lotto.exception;

public class NotMultipleOfLottoPriceException extends IllegalArgumentException {

    private final int lottoPrice;

    public NotMultipleOfLottoPriceException(int lottoPrice) {
        this.lottoPrice = lottoPrice;
    }

    public int getLottoPrice() {
        return lottoPrice;
    }
}
