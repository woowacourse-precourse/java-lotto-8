package lotto.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoManager;
import lotto.model.LottoRank;
import lotto.util.CalculationUtils;
import lotto.util.LottoNumberGenerator;
import lotto.util.LottoValidator;
import lotto.view.InputView;
import lotto.view.OutView;

public class LottoController {
    private final InputView inputView;
    private final OutView outView;

    public LottoController(InputView inputView, OutView outView) {
        this.inputView = inputView;
        this.outView = outView;
    }

    public void execute() {
        int purchaseMoney = requestPurchaseAmount();
        int quantity = CalculationUtils.purchaseQuantityReturn(purchaseMoney);
        System.out.println(outView.formatPurchaseCount(quantity));

        List<Lotto> lottos = generateLottos(quantity);
        System.out.println(outView.formatPurchasedLottos(lottos));

        Lotto winningNumber = requestWinningNumbers();
        int bonusNumber = requestBonusNumbers(winningNumber);

        LottoManager lottoManager = new LottoManager(lottos, winningNumber, bonusNumber);
        Map<LottoRank, Integer> resultMap = lottoManager.calculateResults();

        printStatistics(resultMap, purchaseMoney);
    }

    private List<Lotto> generateLottos(int quantity) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            lottos.add(new Lotto(LottoNumberGenerator.lottoNumberReturn()));
        }
        return lottos;
    }

    private void printStatistics(Map<LottoRank, Integer> resultMap, int purchaseMoney) {
        List<LottoRank> lottoRanks = getRanksForStatistics();

        long totalRewardMoney = 0;
        System.out.println(outView.formatWinningHeader());

        for (LottoRank lottoRank : lottoRanks) {
            int count = resultMap.get(lottoRank);
            if (count != 0) {
                totalRewardMoney += CalculationUtils.totalRewardMoney(lottoRank) * count;
            }
            System.out.println(outView.formatRankMessage(lottoRank, resultMap.get(lottoRank)));
        }
        System.out.println(
                outView.formatTotalProfitRate(CalculationUtils.calculateProfitRate(purchaseMoney, totalRewardMoney)));
    }

    private List<LottoRank> getRanksForStatistics() {
        List<LottoRank> ranks = new ArrayList<>(List.of(LottoRank.values()));
        ranks.remove(LottoRank.MISS);
        return ranks.reversed();
    }

    private int requestBonusNumbers(Lotto winningNumber) {
        while (true) {
            try {
                int bonusNumber = LottoValidator.parseNumber(inputView.bonusNumberInput());
                LottoValidator.validateBonusNumber(winningNumber.getNumbers(), bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
        }
    }

    private Lotto requestWinningNumbers() {
        while (true) {
            try {
                Lotto winningNumbers = new Lotto(LottoValidator.parseWinningNumbers(inputView.winningNumberInput()));
                LottoValidator.validateNumbers(winningNumbers.getNumbers());
                return winningNumbers;
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
        }
    }

    private int requestPurchaseAmount() {
        while (true) {
            try {
                int purchaseMoney = LottoValidator.parseNumber(inputView.enterPurchaseAmount());
                LottoValidator.validateAmount(purchaseMoney);
                return purchaseMoney;
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
        }
    }
}
