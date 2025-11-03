package lotto.Model;

import static java.util.stream.Collectors.summingInt;
import static lotto.Constant.LottoConstant.*;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lotto.Utils.RandomsUtil;

public class Lottos {
    private List<Lotto> lottos;
    private RandomsUtil randomsUtil = new RandomsUtil();

    public Lottos(int count) {
        this.lottos = generateLottos(count);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    private List<Lotto> generateLottos(int count) {
        return Stream.of(new Lotto[count])
            .map(ignored -> generateLotto())
            .toList();
    }

    private Lotto generateLotto() {
        return new Lotto(randomsUtil.pickUniqueNumbersInRange(
            MIN_LOTTO_NUMBER.getValue(),
            MAX_LOTTO_NUMBER.getValue(),
            LOTTO_NUMBER_COUNT.getValue()));
    }

    public Map<Rank, Integer> getRanks(List<Integer> winningNumbers, int bonusNumber) {
        Map<Rank, Long> actualRanks = lottos.stream()
            .map(lotto -> lotto.getRank(winningNumbers, bonusNumber))
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return Arrays.stream(Rank.values())
            .sorted(Comparator.comparing(Rank::ordinal).reversed())
            .collect(Collectors.toMap(
                Function.identity(),
                rank -> actualRanks.getOrDefault(rank, 0L).intValue(),
                (a, b) -> a,
                LinkedHashMap::new
            ));
    }

    private int getTotalPrize(Map<Rank, Integer> ranks) {
        return ranks.entrySet().stream()
            .mapToInt(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
            .sum();
    }

    public double getEarningRate(Map<Rank, Integer> ranks) {
        int totalPrize = getTotalPrize(ranks);
        int totalCost = lottos.size() * LOTTO_PRICE.getValue();
        return (double) totalPrize / totalCost * 100;
    }
}
