package lotto.controller;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoResult;
import lotto.domain.LottoTickets;
import lotto.domain.Money;
import lotto.domain.WinningLotto;
import lotto.service.LottoGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private static final String ERROR_NOT_A_NUMBER = "[ERROR] 구입 금액은 숫자여야 합니다.";
    private static final String ERROR_INVALID_WINNING_NUMBER_FORMAT = "[ERROR] 당첨 번호는 쉼표(,)로 구분된 숫자여야 합니다.";

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoGenerator lottoGenerator = new LottoGenerator();

    public void run() {
        Money purchaseAmount = readPurchaseAmountWithRetry();
        LottoTickets lottoTickets = lottoGenerator.generate(purchaseAmount);
        outputView.printLottoTickets(lottoTickets);

        WinningLotto winningLotto = readWinningLottoWithRetry();

        LottoResult result = lottoTickets.calculateWinningResults(winningLotto);

        outputView.printWinningResults(result);
        outputView.printProfitRate(result.calculateProfitRate(purchaseAmount));
    }

    private Money readPurchaseAmountWithRetry() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                int amount = parseAmount(input);

                return new Money(amount);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int parseAmount(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_A_NUMBER);
        }
    }

    private WinningLotto readWinningLottoWithRetry() {
        Lotto winningNumbers = readWinningNumbersWithRetry();

        while(true) {
            try {
                String input = inputView.readBonusNumber();
                LottoNumber bonusNumber = parseBonusNumber(input);

                return new WinningLotto(winningNumbers, bonusNumber);
            } catch(IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private Lotto readWinningNumbersWithRetry() {
        while(true) {
            try {
                String input = inputView.readWinningNumbers();
                return parseWinningNumbers(input);
            } catch(IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private Lotto parseWinningNumbers(String input) {
       try {
           List<LottoNumber> numbers = Arrays.stream(input.split(","))
                   .map(String::trim)
                   .map(Integer::parseInt)
                   .map(LottoNumber::new)
                   .collect(Collectors.toList());

           return new Lotto(numbers);
       } catch(NumberFormatException e) {
           throw new IllegalArgumentException(ERROR_INVALID_WINNING_NUMBER_FORMAT);
       }
    }

    private LottoNumber parseBonusNumber(String input) {
        try {
            int number = Integer.parseInt(input.trim());
            return new LottoNumber(number);
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_A_NUMBER);
        }
    }
}