package lotto.Controller;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import lotto.Domain.Lotto;
import lotto.Domain.Rank;
import lotto.Service.LottoMachine;
import lotto.Service.LottoStatics;
import lotto.View.InputView;
import lotto.View.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        int purchaseAmount = readWithRetry(inputView::readPurchaseAmount);
        List<Lotto> lottos = lottoMachine.purchase(purchaseAmount);
        outputView.printLottos(lottos);

        // 테스트 필요
        List<Integer> winningNumbers = readWithRetry(inputView::readWinningNumbers);
        int bonusNumber = readWithRetry(() -> inputView.readBonusNumber(winningNumbers));

        LottoStatics statistics = calculateStatistics(lottos, winningNumbers, bonusNumber, purchaseAmount);
        outputView.printStatistics(statistics);
    }

    private <T> T readWithRetry(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private LottoStatics calculateStatistics(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber, int purchaseAmount) {
        List<Rank> ranks = lottos.stream()
                .map(lotto -> {
                    int matchCount = (int) lotto.getNumbers().stream()
                            .filter(winningNumbers::contains)
                            .count();
                    boolean matchBonus = lotto.getNumbers().contains(bonusNumber);
                    return Rank.valueOf(matchCount, matchBonus);
                })
                .collect(Collectors.toList());
        return new LottoStatics(ranks, purchaseAmount);
    }

}
