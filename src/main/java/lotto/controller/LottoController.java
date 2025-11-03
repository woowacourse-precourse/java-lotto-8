package lotto.controller;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.util.Constants;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmount();
        int numberOfLottos = calculateNumberOfLottos(purchaseAmount);
        List<Lotto> purchasedLottos = lottoMachine.generateLottos(numberOfLottos);
        outputView.printPurchasedLottos(purchasedLottos);

        Lotto winningLottoNumbers = readWinningNumbers();
    }

    private int readPurchaseAmount() {
        while(true) {
            try {
                String amount = inputView.readPurchaseAmount();
                return validatePurchaseAmount(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int validatePurchaseAmount(String amount) {
        int parsedAmount;
        try {
            parsedAmount = Integer.parseInt(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Constants.ERROR_INVALID_NUMBER_FORMAT);
        }

        return parsedAmount;
    }

    private int calculateNumberOfLottos(int purchaseAmount) {
        return purchaseAmount / Constants.LOTTO_PRICE;
    }

    private Lotto readWinningNumbers() {
        while (true) {
            try {
                String numbersInput = inputView.readWinningNumbers();
                List<Integer> numbers = parseLottoNumbers(numbersInput);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> parseLottoNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Constants.ERROR_INVALID_NUMBER_FORMAT);
        }
    }

}
