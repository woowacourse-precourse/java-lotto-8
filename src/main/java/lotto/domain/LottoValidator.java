package lotto.domain;

import java.util.List;

public class LottoValidator {

    public void isRightPurchaseAmount(String s) {
        int amount;

        try {
            amount = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("숫자로 된 금액을 입력하세요");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("양수로 된 금액을 입력하세요.");
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("1000원 단위의 금액을 입력하세요.");
        }
    }

    public void validate(Lotto lotto) {
        if (lotto.getNumbers().size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }
}
