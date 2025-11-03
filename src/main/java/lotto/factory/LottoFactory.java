package lotto.factory;

import lotto.domain.Lotto;

import java.util.List;

public interface LottoFactory {

    List<Lotto> printLotto(int amount);

}
