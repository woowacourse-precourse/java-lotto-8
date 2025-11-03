package lotto.controller;

import java.util.HashMap;
import java.util.List;
import lotto.common.ErrorMessage;
import lotto.common.LottoConstants;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoMatcher;
import lotto.domain.LottoProfitCalculator;
import lotto.domain.LottoRank;
import lotto.domain.WinningLotto;
import lotto.domain.WinningNumber;
import lotto.view.Input;
import lotto.view.LottoPrinter;

public class LottoController {
    public void run() {
        int purchaseAmount = inputPurchaseAmount();

        List<Lotto> lottos = purchaseLottos(purchaseAmount);

        WinningLotto winningLotto = inputWinningLotto();

        HashMap<LottoRank, Integer> matchResult = matchLottos(lottos, winningLotto);
        printResults(matchResult, purchaseAmount);
    }

    private int inputPurchaseAmount() {
        while (true) {
            try {
                LottoPrinter.printPurchaseAmountPrompt();
                int purchaseAmount = Input.readPurchaseAmount();
                validatePurchaseAmount(purchaseAmount);
                System.out.println();
                return purchaseAmount;
            } catch (NumberFormatException e) {
                System.out.println(ErrorMessage.INVALID_PURCHASE_AMOUNT.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validatePurchaseAmount(int amount) {
        if (amount < LottoConstants.LOTTO_PRICE || amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_UNIT.getMessage());
        }
    }

    private List<Lotto> purchaseLottos(int purchaseAmount) {
        List<Lotto> lottos = LottoMachine.buy(purchaseAmount);
        LottoPrinter.printPurchasedLottos(lottos);
        System.out.println();
        return lottos;
    }

    private WinningLotto inputWinningLotto() {
        while (true) {
            try {
                WinningNumber winningNumber = inputWinningNumber();
                BonusNumber bonusNumber = inputBonusNumber();
                return new WinningLotto(winningNumber, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumber inputWinningNumber() {
        while (true) {
            try {
                LottoPrinter.printWinningNumberPrompt();
                List<Integer> numbers = Input.readWinningNumbers();
                return new WinningNumber(numbers);
            } catch (NumberFormatException e) {
                System.out.println(ErrorMessage.INVALID_WINNING_NUMBER_FORMAT.getMessage());
            }
            catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private BonusNumber inputBonusNumber() {
        while (true) {
            try {
                LottoPrinter.printBonusNumberPrompt();
                int number = Input.readBonusNumber();
                return new BonusNumber(number);
            } catch (NumberFormatException e) {
                System.out.println(ErrorMessage.INVALID_BONUS_NUMBER_FORMAT.getMessage());
            }
            catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private HashMap<LottoRank, Integer> matchLottos(List<Lotto> lottos, WinningLotto winningLotto) {
        return LottoMatcher.match(lottos, winningLotto);
    }

    private void printResults(HashMap<LottoRank, Integer> matchResult, int purchaseAmount) {
        LottoPrinter.printMatchStatistics(matchResult);

        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);
        LottoPrinter.printProfitRate(profitRate);
    }
}
