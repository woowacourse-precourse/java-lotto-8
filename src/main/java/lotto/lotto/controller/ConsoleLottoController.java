package lotto.lotto.controller;

import lotto.lotto.model.Lotto;
import lotto.lotto.service.LottoService;
import lotto.view.inputview.payinputview.PayInputView;
import lotto.view.outputview.OutputView;

import java.util.List;

public class ConsoleLottoController {
    private final PayInputView payInputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public ConsoleLottoController(
            PayInputView payInputView,
            OutputView outputView,
            LottoService lottoService
    ) {
        this.payInputView = payInputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        int number = payInputView.inputPayMoney();
        List<Lotto> lottos = lottoService.generateLottos(number);
        outputView.LottosOutputView(lottos);
    }
}
