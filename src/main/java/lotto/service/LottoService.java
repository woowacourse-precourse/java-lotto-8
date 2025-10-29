// src/main/java/lotto/service/LottoService.java
package lotto.service;

// 비즈니스 로직 처리
import java.util.List;

import lotto.domain.Lotto;

public class LottoService {
    private static final int PRICE = 1000;

    public int purchaseCountOf(long amount) {
        validateAmount(amount);
        return (int) (amount / PRICE);
    }

    // 1,000원 단위의 양수인지 검증
    private void validateAmount(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액이 1000원 이상 양수야 합니다.");
        }
        if (amount % PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위야 합니다.");
        }
    }

    public List<Lotto> issue(int count) {
        return List.of();
    }
}
