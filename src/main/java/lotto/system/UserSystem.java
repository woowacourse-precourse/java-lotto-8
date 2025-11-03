package lotto.system;

import java.util.List;
import lotto.controller.LottoController;
import lotto.dto.LottoInfo;
import lotto.ui.InputView;
import lotto.ui.OutputView;

public class UserSystem {
    InputView inputView;
    OutputView outputView;
    LottoController lottoController;

    public UserSystem(InputView inputView, OutputView outputView, LottoController lottoController) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoController = lottoController;
    }

    public void startSystem() {
        int cash = inputCash();
        List<LottoInfo> LottoInfos = lottoController.generateLotto(cash);
        OutputView.printGeneratedLotto(LottoInfos);
    }

    private int inputCash() {
        System.out.println(OutputView.PURCHASE_CASH_PROMPT);
        String inputCash = InputView.input();

        return validateInteger(inputCash);
    }


    private int validateInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new SystemError(SystemError.OVER_RANGE_NUMBER_MESSAGE);
        }
    }

}
