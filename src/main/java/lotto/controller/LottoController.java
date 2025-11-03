package lotto.controller;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoResults;
import lotto.domain.PurchaseAmount;
import lotto.domain.PurchasedLottoes;
import lotto.domain.WinningLotto;
import lotto.util.ErrorMessage;
import lotto.util.Parser;
import lotto.view.Input;
import lotto.view.Output;

public class LottoController {
    private LottoController() {
    }

    public static void run() {
        int rawAmount = readValidPurchaseAmount();
        PurchaseAmount amount = PurchaseAmount.from(rawAmount);
        Output.printPurchaseConfirmation(amount.getLottoCount());

        List<Lotto> lottoes = generateLottoes(amount.getLottoCount());
        PurchasedLottoes purchasedLottes = PurchasedLottoes.from(lottoes);
        System.out.println(purchasedLottes.toString());

        WinningLotto winningLotto = readValidWinningLotto();


        LottoResults lottoResults = purchasedLottes.checkResults(winningLotto);
        double profitRate = lottoResults.calculateProfitRate(rawAmount);

        Output.printWinningStatistics(lottoResults);
        Output.printTotalReturnRate(profitRate);
    }

    private static List<Lotto> generateLottoes(int count) {
        List<List<Integer>> numberLists = LottoGenerator.getLottoTickets(count);
        List<Lotto> lottoes = new ArrayList<>();
        for (List<Integer> numbers : numberLists) {
            Lotto lotto = new Lotto(numbers);
            lottoes.add(lotto);
        }
        return lottoes;
    }

    private static int readValidPurchaseAmount() {
        while (true) {
            try {
                String userInput = Input.readPurchaseAmount();
                int rawAmount = Parser.parseInteger(userInput);
                PurchaseAmount.from(rawAmount);
                return rawAmount;
            } catch (IllegalArgumentException e) {
                Output.printErrorMessage(e.getMessage());
            }
        }
    }

    private static WinningLotto readValidWinningLotto() {
        List<Integer> winningNumbers = readValidWinningNumbers();
        int bonusNumber = readValidBonusNumber(winningNumbers);
        return WinningLotto.from(winningNumbers, bonusNumber);
    }

    private static List<Integer> readValidWinningNumbers() {
        while (true) {
            try {
                String userInput = Input.readWinningNumbers();
                List<Integer> numbers = Parser.parseNumbers(userInput);
                new Lotto(numbers);
                return numbers;
            } catch (IllegalArgumentException e) {
                Output.printErrorMessage(e.getMessage());
            }
        }
    }

    private static int readValidBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String userInput = Input.readBonusNumber();
                int bonusNumber = Parser.parseInteger(userInput);
                new BonusNumber(bonusNumber);

                validateBonusNumberDuplication(winningNumbers, bonusNumber);

                return bonusNumber;
            } catch (IllegalArgumentException e) {
                Output.printErrorMessage(e.getMessage());
            }
        }
    }

    private static void validateBonusNumberDuplication(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_NUMBER_DUPLICATE.getMessage());
        }
    }
}