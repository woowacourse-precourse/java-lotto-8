package lotto.view;

import lotto.model.LottoMachine;
import lotto.service.LottoService;

public class OutputView {

    public void printLottoNumber(LottoService lottoService) {
        lottoService.printMiddleResult();
    }

    public void winningStatistics(LottoService lottoService) {
        lottoService.printResult();
    }
}
