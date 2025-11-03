package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.LottoTickets;
import lotto.Rank;

import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class LottoService {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    public LottoTickets purchaseLottos(int amount) {
        int count = calculateLottoCount(amount);
        List<Lotto> tickets = generateLottos(count);
        return new LottoTickets(tickets);
    }

    private int calculateLottoCount(int amount) {
        return amount / LOTTO_PRICE;
    }

    private List<Lotto> generateLottos(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> generateLotto())
                .toList();
    }

    private Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);
        return new Lotto(numbers);
    }

    public double calculateProfitRate(int purchaseAmount, Map<Rank, Long> statistics) {
        long totalPrize = calculateTotalPrize(statistics);
        return ((double) totalPrize / purchaseAmount) * 100;
    }

    private long calculateTotalPrize(Map<Rank, Long> statistics) {
        return statistics.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }
}
