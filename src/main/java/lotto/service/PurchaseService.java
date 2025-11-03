package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.entity.Lotto;
import lotto.domain.vo.PurchasePrice;
import lotto.generator.NumberGenerator;

public class PurchaseService {

    private final NumberGenerator generator;

    public PurchaseService(NumberGenerator generator) {
        this.generator = generator;
    }

    public List<Lotto> purchase(PurchasePrice purchasePrice) {
        int count = purchasePrice.IssueCount();
        return issue(count);
    }

    private List<Lotto> issue(int count) {
        final List<Lotto> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            result.add(new Lotto(generator.generate()));
        }
        return result;
    }
}
