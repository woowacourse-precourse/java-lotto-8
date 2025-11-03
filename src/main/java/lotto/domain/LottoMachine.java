package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import lotto.constants.LottoGameConstants;

public class LottoMachine {

    private final Supplier<List<Integer>> numberGenerator;

    private static final int INITIAL_COUNT = 0;

    public LottoMachine() {
        this.numberGenerator = () -> Randoms.pickUniqueNumbersInRange(
                LottoGameConstants.LOTTO_NUMBER_MIN,
                LottoGameConstants.LOTTO_NUMBER_MAX,
                LottoGameConstants.LOTTO_NUMBER_COUNT
        );
    }

    public LottoMachine(Supplier<List<Integer>> numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public List<Lotto> purchaseLottos(int money) {
        int purchaseCount = calculatePurchaseCount(money);
        return generateLottos(purchaseCount);
    }

    private int calculatePurchaseCount(int money) {
        return money / LottoGameConstants.LOTTO_PRICE;
    }

    private List<Lotto> generateLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(createLotto());
        }
        return lottos;
    }

    private Lotto createLotto() {
        List<Integer> numbers = numberGenerator.get();
        return new Lotto(numbers);
    }

    public LottoResult calculateResult(List<Lotto> userLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> statistics = initializeStatistics();
        fillStatistics(statistics, userLottos, winningLotto);
        return new LottoResult(statistics);
    }

    private Map<Rank, Integer> initializeStatistics() {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.getRanksForStatistics()) {
            statistics.put(rank, INITIAL_COUNT);
        }
        return statistics;
    }

    private void fillStatistics(Map<Rank, Integer> statistics, List<Lotto> userLottos, WinningLotto winningLotto) {
        for (Lotto userLotto : userLottos) {
            Rank rank = winningLotto.calculateRank(userLotto);
            addRankToStatistics(statistics, rank);
        }
    }

    private void addRankToStatistics(Map<Rank, Integer> statistics, Rank rank) {
        if (rank == Rank.MISS) {
            return;
        }
        statistics.put(rank, statistics.getOrDefault(rank, 0) + 1);
    }

}