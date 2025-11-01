package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Game {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoGenerator lottoGenerator = new LottoGenerator();

    public void run() {
        int money = inputView.lottoInput();
        int count = money / 1000;

        List<Lotto> lottos = lottoGenerator.generateLottos(count);
        outputView.printLottoList(lottos);

        List<Integer> winningNumbers = inputView.winnerLotto();
        int bonus = inputView.bonusNumber();

        LottoRankCalculator calculator = new LottoRankCalculator(winningNumbers, bonus);
        Map<Rank, Integer> results = new HashMap<>();

        for (Lotto lotto : lottos) {
            Rank rank = calculator.calculateRank(lotto.getNumbers());
            results.put(rank, results.getOrDefault(rank, 0) + 1);
        }

        outputView.printStatistics(results, money);
    }
}
