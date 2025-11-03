package lotto.controller;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.PrizeCalculator;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final LottoMachine lottoMachine = new LottoMachine();

    public void run() {
        int puttedAmount = repeat(InputView::inputMoney);
        List<Lotto> lottos = repeat(() -> lottoMachine.buyLottos(puttedAmount));
        OutputView.printLottos(lottos);

        WinningNumbers winningNumbers = createWinningNumbers();

        PrizeCalculator prizeCalculator = calculateTotalPrize(lottos, winningNumbers);
        OutputView.printResult(puttedAmount, prizeCalculator);
    }

    private WinningNumbers createWinningNumbers() {
        Lotto sixWinNums = repeat(InputView::inputWinningNumbers);
        BonusNumber bonusNumber = repeat(() -> InputView.inputBonusNumber(sixWinNums));
        return new WinningNumbers(sixWinNums, bonusNumber);
    }

    private PrizeCalculator calculateTotalPrize(List<Lotto> lottos, WinningNumbers winningNumbers) {
        Map<Rank, Integer> result = lottos.stream()
                .map(lotto -> lotto.getRank(winningNumbers))
                .collect(Collectors.groupingBy(
                        Function.identity(), () -> new EnumMap<>(Rank.class),
                        Collectors.summingInt(e -> 1)
                ));
        return new PrizeCalculator(result);
    }

    private <T> T repeat(Supplier<T> suppier) {
        try {
            return suppier.get();
        } catch (IllegalArgumentException | IllegalStateException e) {
            OutputView.printError(e.getMessage());
            return repeat(suppier);
        }
    }
}
