package lotto;

import java.util.List;
import lotto.view.ConsoleInput;
import lotto.view.ConsoleOutput;

public class LottoGame {
    private final ConsoleInput input;
    private final ConsoleOutput output;
    private final LottoGenerator generator;

    public LottoGame(ConsoleInput input, ConsoleOutput output) {
        this.input = input;
        this.output = output;
        this.generator = new LottoGenerator();
    }

    public void run() {
        LottoPurchase purchase = getPurchase();
        List<Lotto> lottos = generateLottos(purchase);
        WinningLotto winningLotto = getWinningLotto();
        printResult(lottos, winningLotto, purchase);
    }

    private LottoPurchase getPurchase() {
        while (true) {
            try {
                int amount = input.readPurchaseAmount();
                return new LottoPurchase(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Lotto> generateLottos(LottoPurchase purchase) {
        List<Lotto> lottos = generator.generate(purchase.getLottoCount());
        output.printPurchaseCount(lottos.size());
        output.printLottos(lottos);
        return lottos;
    }

    private WinningLotto getWinningLotto() {
        Lotto winningNumbers = getWinningNumbers();
        int bonusNumber = getBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private Lotto getWinningNumbers() {
        while (true) {
            try {
                List<Integer> numbers = input.readWinningNumbers();
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int getBonusNumber(Lotto winningNumbers) {
        while (true) {
            try {
                int bonusNumber = input.readBonusNumber();
                new WinningLotto(winningNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void printResult(List<Lotto> lottos, WinningLotto winningLotto, LottoPurchase purchase) {
        LottoResult result = new LottoResult(lottos, winningLotto);

        output.printStatisticsHeader();
        result.printStatistics(output);
        output.printProfitRate(result.calculateProfitRate(purchase.getAmount()));
    }
}
