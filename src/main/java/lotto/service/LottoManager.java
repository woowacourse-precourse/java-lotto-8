package lotto.service;

public class LottoManager {
    private void validateLottoBuyPrice(int price) {
        if (price < 1) {
            throw new IllegalArgumentException("로또 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
        if (price % 1000 != 0) {
            throw new IllegalArgumentException("로또 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
    }


}
