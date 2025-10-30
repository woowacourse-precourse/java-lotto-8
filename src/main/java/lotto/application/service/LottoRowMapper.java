package lotto.application.service;

import lotto.application.port.inbound.model.LottoRow;
import lotto.domain.lotto.Lotto;

public class LottoRowMapper {
    public LottoRow toRow(Lotto lotto) {
        return new LottoRow(lotto.value());
    }
}
