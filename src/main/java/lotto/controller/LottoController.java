package lotto.controller;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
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
        int bonusNumber = readBonusNumber(winningLottoNumbers);
        WinningLotto winningLotto = new WinningLotto(winningLottoNumbers, bonusNumber);

        Map<LottoResult, Integer> results = calculateLottoResults(purchasedLottos, winningLotto);
        printWinningStatistics(results);

        double totalReturnRate = calculateTotalReturnRate(results, purchaseAmount);
        outputView.printTotalReturnRate(totalReturnRate);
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

    private int readBonusNumber(Lotto winningLottoNumbers) {
        while (true) {
            try {
                String bonusInput = inputView.readBonusNumber();
                int bonusNumber = parseBonusNumber(bonusInput);
                new WinningLotto(winningLottoNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int parseBonusNumber(String input) {
        try {
            int parsedNumber = Integer.parseInt(input.trim());
            if (parsedNumber < Constants.MIN_LOTTO_NUMBER || parsedNumber > Constants.MAX_LOTTO_NUMBER) {
                throw new IllegalArgumentException(Constants.ERROR_INVALID_LOTTO_NUMBER_RANGE);
            }
            return parsedNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Constants.ERROR_INVALID_NUMBER_FORMAT);
        }
    }

    private Map<LottoResult, Integer> calculateLottoResults(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        Map<LottoResult, Integer> results = new EnumMap<>(LottoResult.class);
        for (LottoResult result : LottoResult.values()) {
            results.put(result, 0);
        }

        for (Lotto purchasedLotto : purchasedLottos) {
            int matchCount = purchasedLotto.countMatchingNumbers(winningLotto.getLotto());
            boolean matchBonus = purchasedLotto.containsBonusNumber(winningLotto.getBonusNumber());
            LottoResult result = LottoResult.valueOf(matchCount, matchBonus);
            if (result != LottoResult.NONE) {
                results.put(result, results.get(result) + 1);
            }
        }
        return results;
    }

    private void printWinningStatistics(Map<LottoResult, Integer> results) {
        outputView.printWinningStatisticsHeader();
        for (LottoResult result : LottoResult.getRankedResults()) {
            outputView.printWinningResult(result.getDescription(), results.getOrDefault(result, 0));
        }
    }

    private double calculateTotalReturnRate(Map<LottoResult,Integer> results, int purchaseAmount) {
        long totalPrizeMoney = 0;
        for (Map.Entry<LottoResult, Integer> entry : results.entrySet()) {
            LottoResult result = entry.getKey();
            int count = entry.getValue();
            totalPrizeMoney += result.getPrizeMoney() * count;
        }

        if (purchaseAmount == 0) {
            return 0.0;
        }

        double returnRate = (double) totalPrizeMoney / purchaseAmount * 100.0;
        return Math.round(returnRate * 10.0) / 10.0;
    }
}
