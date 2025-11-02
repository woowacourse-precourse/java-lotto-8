package lotto;

import lotto.lotto.controller.ConsoleLottoController;
import lotto.lotto.service.ConsoleLottoService;
import lotto.view.inputview.bonusnumberinputview.BonusNumberInputView;
import lotto.view.inputview.bonusnumberinputview.ConsoleBonusNumberInputView;
import lotto.view.inputview.lottonumbersinputview.ConsoleLottoNumbersInputView;
import lotto.view.inputview.lottonumbersinputview.LottoNumbersInputView;
import lotto.view.inputview.payinputview.ConsolePayInputView;
import lotto.view.inputview.payinputview.PayInputView;
import lotto.view.outputview.OutputView;
import lotto.view.outputview.console.ConsoleOutputView;

public class Application {
    public static void main(String[] args) {
        PayInputView payInputView = new ConsolePayInputView();
        LottoNumbersInputView lottoNumbersInputView = new ConsoleLottoNumbersInputView();
        BonusNumberInputView bonusNumberInputView = new ConsoleBonusNumberInputView();
        OutputView outputView = new ConsoleOutputView();
        ConsoleLottoService lottoService = new ConsoleLottoService();
        ConsoleLottoController consoleLottoController = new ConsoleLottoController(
                payInputView,
                lottoNumbersInputView,
                bonusNumberInputView,
                outputView,
                lottoService
        );
        consoleLottoController.run();
    }
}
