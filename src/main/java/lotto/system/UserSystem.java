package lotto.system;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.controller.LottoController;
import lotto.dto.LottoInfo;
import lotto.ui.InputView;
import lotto.ui.OutputView;
import lotto.util.Parser;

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

        List<Integer> winningNumbers = inputWinningNum();
        int bonusNumber = inputBonusNum();
        lottoController.generateWinningLotto(winningNumbers, bonusNumber);
    }

    private int inputCash() {
        System.out.println(OutputView.PURCHASE_CASH_PROMPT);
        String inputCash = InputView.input();

        return validateInteger(inputCash);
    }

    private List<Integer> inputWinningNum() {
        System.out.println(OutputView.WINNING_NUM_PROMPT);
        String inputWinningNum = InputView.input();
        String[] splitInput = Parser.parserByComma(inputWinningNum);

        return Arrays.stream(splitInput)
                .map(value -> validateInteger(value))
                .collect(Collectors.toList());
    }

    private int inputBonusNum() {
        System.out.println(OutputView.BONUS_NUM_PROMPT);
        String bonusNum = InputView.input();

        return validateInteger(bonusNum);
    }

    private int validateInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new SystemError(SystemError.OVER_RANGE_NUMBER_MESSAGE);
        }
    }

}
