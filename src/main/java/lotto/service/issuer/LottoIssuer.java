package lotto.service.issuer;

import java.util.List;
import lotto.domain.Lotto;

public interface LottoIssuer {
    List<Lotto> issue(int money);
}
