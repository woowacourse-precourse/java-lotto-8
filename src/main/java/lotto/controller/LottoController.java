package lotto.controller;

import java.util.List;
import lotto.enums.WinningRank;
import lotto.model.Lotto;
import lotto.model.LottoGenerator;
import lotto.model.LottoStatistics;
import lotto.model.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    public void startLotto() {
        Long purchase = InputView.purchase();
        List<Lotto> lottos = generateLottos(purchase);
        printLottos(lottos);
        WinningNumbers winningNumbers = inputWinningNumbers();
        LottoStatistics statistics = compileStatistics(purchase, lottos, winningNumbers);
        printResult(statistics);
    }

    private static List<Lotto> generateLottos(Long purchase) {
        LottoGenerator lottoGenerator = new LottoGenerator(purchase);
        return lottoGenerator.generate();
    }

    private static void printLottos(List<Lotto> lottos) {
        List<List<Integer>> lottoNumbers = lottos.stream()
                .map(Lotto::getNumbers)
                .toList();
        OutputView.printLottoNumbers(lottoNumbers);
    }

    private static WinningNumbers inputWinningNumbers() {
        List<Integer> lottoNumbers = InputView.winningNumbers();
        Integer bonus = InputView.bonusNumber(lottoNumbers);
        return new WinningNumbers(lottoNumbers, bonus);
    }

    private static LottoStatistics compileStatistics(Long purchase, List<Lotto> lottos, WinningNumbers winningNumbers) {
        LottoStatistics statistics = new LottoStatistics(purchase);
        for (Lotto lotto : lottos) {
            WinningRank rank = lotto.match(winningNumbers);
            statistics.record(rank);
        }
        return statistics;
    }

    private static void printResult(LottoStatistics statistics) {
        OutputView.printResult(statistics.getWinningCount(), statistics.calculateYield());
    }
}
