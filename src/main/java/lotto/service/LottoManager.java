package lotto.service;

import lotto.util.LottoNumberGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

import static lotto.service.LottoConfig.*;

public class LottoManager {
    private void validateLottoBuyPrice(int price) {
        if (price < 1) {
            throw new IllegalArgumentException("로또 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
        if (price % 1000 != 0) {
            throw new IllegalArgumentException("로또 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
    }

    private void validateLottoNumber(int lottoNumber) {
        if (lottoNumber < STARTING_NUMBER || lottoNumber > ENDING_NUMBER) {
            throw new IllegalArgumentException("로또 번호는 1~45 사이의 자연수여야 합니다.");
        }
    }

    private void validateWinningNumbers(List<Integer> winningNumbers) {
        for (int i = 0; i < winningNumbers.size(); i++) {
            validateLottoNumber(winningNumbers.get(i));
        }
    }

    private void validateBonusNumberNotInWinningNumbers(int bonusNumber, List<Integer> winningNumbers) {
        Set<Integer> winningNumberSet = new HashSet<>(winningNumbers);
        if (winningNumberSet.contains(bonusNumber)) throw new IllegalArgumentException("보너스 번호와 당첨 번호는 중복될 수 없습니다.");
    }

    private void validateBonusNumber(int bonusNumber, List<Integer> winningNumbers) {
        try {
            validateLottoNumber(bonusNumber);
            validateBonusNumberNotInWinningNumbers(bonusNumber, winningNumbers);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    private int calculateLottoAmount(int price) {
        return price / LOTTO_PRICE;
    }

    private List<Lotto> generateLottos(int amount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            lottos.add(new Lotto(LottoNumberGenerator.generateLottoNumber()));
        }
        return lottos;
    }

    public void runLottoManager() {
        int lottoBuyPrice = getLottoBuyPrice();
        int lottoAmount = getLottoAmount(lottoBuyPrice);

        List<Lotto> lottos = getLottos(lottoAmount);
        Lotto winningNumbers = getWinningNumbers();
        int bonusNumber = getBonusNumber(winningNumbers.getNumbers());

        Map<LottoResult, Integer> totalLottoResult = getLottoResultCountMap(lottos, winningNumbers, bonusNumber);

        double revenueRate = getRevenueRate(lottos, winningNumbers, bonusNumber, lottoAmount);
        printLottoResult(totalLottoResult, revenueRate);
    }

    private List<Lotto> getLottos(int lottoAmount) {
        List<Lotto> lottos = generateLottos(lottoAmount);
        OutputView.printLottoNumbers(lottos);
        return lottos;
    }

    private int getLottoAmount(int lottoBuyPrice) {
        int lottoAmount = calculateLottoAmount(lottoBuyPrice);
        OutputView.printBuyAmount(lottoAmount);
        return lottoAmount;
    }

    private static Map<LottoResult, Integer> getLottoResultCountMap(List<Lotto> lottos, Lotto winningNumbers, int bonusNumber) {
        Map<LottoResult, Integer> totalLottoResult = new LinkedHashMap<>();
        LottoResult[] lottoResults = LottoResult.values();
        for (int i = lottoResults.length - 1; 0 <= i; i--) {
            totalLottoResult.put(lottoResults[i], 0);
        }

        for (Lotto lotto: lottos) {
            LottoResult lottoResult = lotto.getLottoResult(winningNumbers.getNumbers(), bonusNumber);
            totalLottoResult.put(lottoResult, totalLottoResult.get(lottoResult) + 1);
        }
        return totalLottoResult;
    }

    private static double getRevenueRate(List<Lotto> lottos, Lotto winningNumbers, int bonusNumber, int lottoAmount) {
        int revenue = 0;
        for (Lotto lotto: lottos) {
            LottoResult lottoResult = lotto.getLottoResult(winningNumbers.getNumbers(), bonusNumber);
            revenue += lottoResult.getReward();
        }

        double revenueRate = BigDecimal
                .valueOf(revenue * 100.0 / (lottoAmount * LOTTO_PRICE))
                .setScale(1, RoundingMode.HALF_UP)
                .doubleValue();
        return revenueRate;
    }

    private static void printLottoResult(Map<LottoResult, Integer> totalLottoResult, double revenueRate) {
        OutputView.printTotalLottoResult(totalLottoResult);
        OutputView.printRevenueRate(revenueRate);
    }

    private int getBonusNumber(List<Integer> winningNumbers) {
        int bonusNumber;
        while (true) {
            try {
                bonusNumber = InputView.getBonusNumber();
                validateBonusNumber(bonusNumber, winningNumbers);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private Lotto getWinningNumbers() {
        while (true) {
            try {
                List<Integer> winningNumbers = InputView.getWinningNumbers();
                validateWinningNumbers(winningNumbers);
                return new Lotto(winningNumbers);
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private int getLottoBuyPrice() {
        int lottoBuyPrice = -1;
        while (true) {
            try {
                lottoBuyPrice = InputView.getLottoBuyPrice();
                validateLottoBuyPrice(lottoBuyPrice);
                break;
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
        return lottoBuyPrice;
    }
}
