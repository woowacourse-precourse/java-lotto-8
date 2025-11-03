package lotto.domain;

import lotto.Lotto;

@FunctionalInterface
public interface LottoFactory {
    Lotto create();
}