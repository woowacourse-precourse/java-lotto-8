package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {

    private static final int LOTTO_PRICE = 1000;
    private static final String ERROR_INVALID_NUMBER_FORMAT = "구입 금액은 숫자여야 합니다.";
    private static final String ERROR_INVALID_PURCHASE_AMOUNT = "구입 금액은 1,000원 단위여야 합니다.";
    private static final String ERROR_INVALID_WINNING_NUMBER_FORMAT = "당첨 번호는 숫자여야 합니다.";
    private static final String ERROR_INVALID_BONUS_NUMBER_FORMAT = "보너스 번호는 숫자여야 합니다.";
    private static final String DELIMITER = ",";

    public void run() {
        int purchaseAmount = inputPurchaseAmount();
        Lottos lottos = issueLottos(purchaseAmount);
        WinningLotto winningLotto = createWinningLotto();
        LottoResult result = calculateResult(lottos, winningLotto, purchaseAmount);
        printResult(result);
    }

    private int inputPurchaseAmount() {
        while (true) {
            try {
                String input = InputView.readPurchaseAmount();
                return parsePurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private int parsePurchaseAmount(String input) {
        int amount = parseInteger(input);
        validatePurchaseAmount(amount);
        return amount;
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_INVALID_NUMBER_FORMAT);
        }
    }

    private void validatePurchaseAmount(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_INVALID_PURCHASE_AMOUNT);
        }
    }

    private Lottos issueLottos(int purchaseAmount) {
        Lottos lottos = new Lottos(purchaseAmount);
        OutputView.printPurchaseCount(lottos.getCount());
        OutputView.printLottos(lottos.getLottos());
        return lottos;
    }

    private WinningLotto createWinningLotto() {
        while (true) {
            try {
                Lotto lotto = inputWinningNumbers();
                int bonusNumber = inputBonusNumber();
                return new WinningLotto(lotto, bonusNumber);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private Lotto inputWinningNumbers() {
        String input = InputView.readWinningNumbers();
        return parseWinningNumbers(input);
    }

    private Lotto parseWinningNumbers(String input) {
        String[] tokens = input.split(DELIMITER);
        List<Integer> numbers = parseNumbers(tokens);
        return new Lotto(numbers);
    }

    private List<Integer> parseNumbers(String[] tokens) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(parseWinningNumber(token.trim()));
        }
        return numbers;
    }

    private int parseWinningNumber(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_INVALID_WINNING_NUMBER_FORMAT);
        }
    }

    private int inputBonusNumber() {
        String input = InputView.readBonusNumber();
        return parseBonusNumber(input);
    }

    private int parseBonusNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_INVALID_BONUS_NUMBER_FORMAT);
        }
    }

    private LottoResult calculateResult(Lottos lottos, WinningLotto winningLotto, int purchaseAmount) {
        return new LottoResult(lottos, winningLotto, purchaseAmount);
    }

    private void printResult(LottoResult result) {
        OutputView.printStatistics(
                result.getCount(Rank.FIFTH),
                result.getCount(Rank.FOURTH),
                result.getCount(Rank.THIRD),
                result.getCount(Rank.SECOND),
                result.getCount(Rank.FIRST)
        );
        OutputView.printProfitRate(result.getProfitRate());
    }
}