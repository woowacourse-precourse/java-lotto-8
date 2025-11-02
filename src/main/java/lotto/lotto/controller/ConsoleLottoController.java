package lotto.lotto.controller;

import lotto.lotto.model.Lotto;
import lotto.lotto.model.Result;
import lotto.lotto.service.LottoService;
import lotto.view.inputview.bonusnumberinputview.BonusNumberInputView;
import lotto.view.inputview.lottonumbersinputview.LottoNumbersInputView;
import lotto.view.inputview.payinputview.PayInputView;
import lotto.view.outputview.OutputView;

import java.util.List;

public class ConsoleLottoController {
    private final PayInputView payInputView;
    private final LottoNumbersInputView lottoNumbersInputView;
    private final BonusNumberInputView bonusNumberInputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public ConsoleLottoController(
            PayInputView payInputView,
            LottoNumbersInputView lottoNumbersInputView,
            BonusNumberInputView bonusNumberInputView,
            OutputView outputView,
            LottoService lottoService
    ) {
        this.payInputView = payInputView;
        this.lottoNumbersInputView = lottoNumbersInputView;
        this.bonusNumberInputView = bonusNumberInputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        int number = payInputView.inputPayMoney();
        List<Lotto> lottos = lottoService.generateLottos(number);
        outputView.printLottosList(lottos);

        String numberString = lottoNumbersInputView.inputLottoNumbers();
        List<Integer> inputLottoNumbers = lottoService.convertToList(numberString);

        int bonusNumber = bonusNumberInputView.inputBonusNumber(inputLottoNumbers);
        Result result = lottoService.calculateTotalResult(lottos,inputLottoNumbers,bonusNumber);
        outputView.printLastResult(result,number*1000);
    }
}
