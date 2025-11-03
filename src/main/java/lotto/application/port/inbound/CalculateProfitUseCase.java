package lotto.application.port.inbound;

import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningLottoRow;

import java.util.List;

public interface CalculateProfitUseCase {
    Result calculateProfitResult(long money, List<LottoRow> lottoRows, WinningLottoRow winningLottoRow);
}
