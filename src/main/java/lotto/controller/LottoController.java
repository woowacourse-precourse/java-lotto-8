package lotto.controller;

import lotto.Lotto;
import lotto.model.LottoResult;
import lotto.model.Rank;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {

    public void run() {
        int purchaseAmount = readPurchaseAmount();
        int lottoQuantity = purchaseAmount / 1_000;

        List<Lotto> lottos = createLottos(lottoQuantity);
        OutputView.Lottos(lottos);

        Lotto winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber(winningNumbers);

        LottoResult lottoResult = LottoLogic(lottos, winningNumbers, bonusNumber, purchaseAmount);
        OutputView.printLottoResult(lottoResult);
    }

    private int readPurchaseAmount() {
        while (true) {
            try {
                return InputView.purchasePrice();
            } catch (IllegalArgumentException exception) {
                OutputView.printError(exception.getMessage());
            }
        }
    }

    private List<Lotto> createLottos(int quantity) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            lottos.add(new Lotto());
        }
        return lottos;
    }

    private Lotto readWinningNumbers() {
        while (true) {
            try {
                return InputView.winningNumbers();
            } catch (IllegalArgumentException exception) {
                OutputView.printError(exception.getMessage());
            }
        }
    }

    private int readBonusNumber(Lotto winningNumbers) {
        while (true) {
            try {
                int bonusNumber = InputView.bonusNumber();
                validateBonusNumber(winningNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException exception) {
                OutputView.printError(exception.getMessage());
            }
        }
    }

    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private LottoResult LottoLogic(List<Lotto> lottos, Lotto winningNumbers, int bonusNumber, int purchaseAmount) {
        int first = 0;
        int second = 0;
        int third = 0;
        int fourth = 0;
        int fifth = 0;

        for (Lotto lotto : lottos) {
            int matchCount = countMatches(lotto, winningNumbers);
            boolean bonusMatch = lotto.contains(bonusNumber);

            if (matchCount == 6) {
                first++;
                continue;
            }
            if (matchCount == 5 && bonusMatch) {
                second++;
                continue;
            }
            if (matchCount == 5) {
                third++;
                continue;
            }
            if (matchCount == 4) {
                fourth++;
                continue;
            }
            if (matchCount == 3) {
                fifth++;
            }
        }

        int totalReward = first * Rank.FIRST.getReward()
                + second * Rank.SECOND.getReward()
                + third * Rank.THIRD.getReward()
                + fourth * Rank.FOURTH.getReward()
                + fifth * Rank.FIFTH.getReward();

        double profitRate = calculateProfitRate(totalReward, purchaseAmount);
        return new LottoResult(first, second, third, fourth, fifth, profitRate);
    }

    private int countMatches(Lotto lotto, Lotto winningNumbers) {
        int matchCount = 0;
        for (int index = 0; index < 6; index++) {
            if (winningNumbers.contains(lotto.getNumber(index))) {
                matchCount++;
            }
        }
        return matchCount;
    }

    private double calculateProfitRate(int totalReward, int purchaseAmount) {
        if (purchaseAmount == 0) {
            return 0.0;
        }
        double rate = ((double) totalReward / purchaseAmount) * 100;
        return Math.round(rate * 10) / 10.0;
    }
}
