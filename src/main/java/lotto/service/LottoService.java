// src/main/java/lotto/service/LottoService.java
package lotto.service;

// 비즈니스 로직 처리
import java.util.List;

import lotto.domain.Lotto;

/*
 * 비즈니스 로직: 금액 검증과 구매 매수 계산만 담당한다.
 * UI 로직을 포함하지 않는다.
 */
public class LottoService {
    private static final int PRICE = 1000;

    // 구입 금액으로 구매 가능한 매수 계산
    public int purchaseCount(long amount) {
        validAmount(amount);
        return (int) (amount / PRICE);
    }

    // 1,000원 단위의 양수인지 검증
    private void validAmount(long amount) {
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
