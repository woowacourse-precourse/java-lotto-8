package lotto.controller;

import lotto.domain.*;
import lotto.service.LottoGenerator;
import lotto.service.LottoStatistics;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class Controller
{
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoGenerator lottoGenerator;
    private final LottoStatistics lottoStatistics;

    public Controller()
    {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoGenerator = new LottoGenerator();
        this.lottoStatistics = new LottoStatistics();
    }

    public void run()
    {
        PurchaseAmount purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = puchaseLotto(purchaseAmount);
        WinningNumbers winningNumbers = readWinningNumbers();
        BonusNumber bonusNumber = readBonusNumber(winningNumbers);
        showResult(lottos, winningNumbers, bonusNumber, purchaseAmount);
    }

    private PurchaseAmount readPurchaseAmount()
    {
        while (true)
        {
            try
            {
                outputView.printInitPrompt();
                String input = inputView.readLine();
                return new PurchaseAmount(input);
            }
            catch (IllegalArgumentException | IllegalStateException e)
            {
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Lotto> puchaseLotto(PurchaseAmount purchaseAmount)
    {
        List<Lotto> lottos = lottoGenerator.generate(purchaseAmount.getLottoCount());
        outputView.printPurchaseCount(purchaseAmount.getLottoCount());
        outputView.printLottos(lottos);
        return lottos;
    }

    private WinningNumbers readWinningNumbers()
    {
        while (true)
        {
            try
            {
                outputView.printWinningNumbersPrompt();
                String input = inputView.readLine();
                return new WinningNumbers(input);
            }
            catch (IllegalArgumentException | IllegalStateException e)
            {
                outputView.printError(e.getMessage());
            }
        }
    }

    private BonusNumber readBonusNumber(WinningNumbers winningNumbers)
    {
        while (true)
        {
            try
            {
                outputView.printBonusNumberPrompt();
                String input = inputView.readLine();
                return new BonusNumber(input, winningNumbers);
            }
            catch (IllegalArgumentException | IllegalStateException e)
            {
                outputView.printError(e.getMessage());
            }
        }
    }

    private void showResult(List<Lotto> lottos, WinningNumbers winningNumbers,
                            BonusNumber bonusNumber, PurchaseAmount purchaseAmount)
    {
        Map<Rank, Integer> statistics = lottoStatistics.calculateStatistics(
                lottos,
                new Lotto(winningNumbers.getNumbers()),
                bonusNumber.getNumber()
        );

        int totalPrize = lottoStatistics.calculateTotalPrize(statistics);
        double profitRate = lottoStatistics.calculateProfitRate(
                purchaseAmount.getValue(),
                totalPrize
        );

        outputView.printStatisticsHeader();
        outputView.printWinningStatistics(convertToList(statistics));
        outputView.printProfitRate(profitRate);
    }

    private List<Integer> convertToList(Map<Rank, Integer> statistics)
    {
        return List.of(
                statistics.get(Rank.FIFTH),
                statistics.get(Rank.FOURTH),
                statistics.get(Rank.THIRD),
                statistics.get(Rank.SECOND),
                statistics.get(Rank.FIRST)

        );
    }
}
