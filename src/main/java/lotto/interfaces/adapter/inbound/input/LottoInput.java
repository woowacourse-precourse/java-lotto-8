package lotto.interfaces.adapter.inbound.input;

import java.util.List;

public interface LottoInput {
    List<Integer> askNumbers();

    long askPurchaseMoney();

    int askBonusNumber();
}
