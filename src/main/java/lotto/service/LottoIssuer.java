package lotto.service;

import lotto.domain.Lotto;

public class LottoIssuer {
    private final NumberGenerator numberGenerator;

    public LottoIssuer(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public Lotto issueOne() {
        return new Lotto(numberGenerator.generateNumbers());
    }
}
