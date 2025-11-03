package lotto.system;

import java.math.BigDecimal;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import lotto.controller.LottoController;
import lotto.domain.lotto.Lotto;
import lotto.domain.ticket.LottoTicket;
import lotto.domain.winning.WinningLotto;
import lotto.dto.LottoInfo;
import lotto.dto.LottoResultInfo;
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
        var result = getValidLottoPurchase();
        LottoTicket lottoTicket = result.getKey();
        List<LottoInfo> userLotto = result.getValue();

        outputView.printGeneratedLotto(userLotto);

        WinningLotto winningLotto = getValidWinningLotto();

        List<LottoResultInfo> lottoResult = lottoController.matchLottoRank(userLotto, winningLotto);
        outputView.printRankMatchResult(lottoResult);

        BigDecimal lottReturns = lottoController.calculateReturns(lottoResult, lottoTicket);
        outputView.printLottReturns(lottReturns);
    }

    private AbstractMap.SimpleEntry<LottoTicket, List<LottoInfo>> getValidLottoPurchase() {
        return retryUntilValid(() -> {
            int cash = inputCash();
            LottoTicket lottoTicket = new LottoTicket(cash);
            List<LottoInfo> userLotto = lottoController.generateLotto(lottoTicket);
            return new AbstractMap.SimpleEntry<>(lottoTicket, userLotto);
        });
    }

    private WinningLotto getValidWinningLotto() {
        Lotto winningLottoNumbers = retryUntilValid(() -> {
            List<Integer> winningNumbers = inputWinningNum();
            return lottoController.generateWinningLottoNumbers(winningNumbers);
        });

        return retryUntilValid(() -> {
            int bonusNumber = inputBonusNum();
            return lottoController.generateWinningLotto(winningLottoNumbers, bonusNumber);
        });
    }


    private <T> T retryUntilValid(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private int inputCash() {
        System.out.println(OutputView.PURCHASE_CASH_PROMPT);
        String inputCash = inputView.input();

        return validateInteger(inputCash);
    }

    private List<Integer> inputWinningNum() {
        System.out.println(OutputView.WINNING_NUM_PROMPT);
        String inputWinningNum = inputView.input();
        String[] splitInput = Parser.parserByComma(inputWinningNum);

        return Arrays.stream(splitInput)
                .map(value -> validateInteger(value))
                .collect(Collectors.toList());
    }

    private int inputBonusNum() {
        System.out.println(OutputView.BONUS_NUM_PROMPT);
        String bonusNum = inputView.input();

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
