package lotto.lotto.controller;

import lotto.lotto.model.Lotto;
import lotto.lotto.service.LottoService;
import lotto.view.inputview.lottonumbersinputview.LottoNumbersInputView;
import lotto.view.inputview.payinputview.PayInputView;
import lotto.view.outputview.OutputView;

import java.util.List;

public class ConsoleLottoController {
    private final PayInputView payInputView;
    private final LottoNumbersInputView lottoNumbersInputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public ConsoleLottoController(
            PayInputView payInputView,
            LottoNumbersInputView lottoNumbersInputView,
            OutputView outputView,
            LottoService lottoService
    ) {
        this.payInputView = payInputView;
        this.lottoNumbersInputView = lottoNumbersInputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        int number = payInputView.inputPayMoney();
        List<Lotto> lottos = lottoService.generateLottos(number);
        outputView.LottosOutputView(lottos);

        String numberString = lottoNumbersInputView.inputLottoNumbers();
        List<Integer> inputLottoNumbers = lottoService.convertToList(numberString);
        Lotto resultLotto = new Lotto(inputLottoNumbers);
    }
}
