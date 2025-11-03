package lotto.LottoService;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.Dto.Lotto;
import lotto.Dto.LottoResult;
import lotto.Dto.LottoTickets;
import lotto.Dto.Rank;
import lotto.Framework.Component;

@Component
public class LottoService {

    public LottoTickets purchaseLottos(int price) {
        int lottoCount = price / 1000;

        List<Lotto> purchasedTickets = new ArrayList<>();

        for (int i = 0; i < lottoCount; i++) {
            List<Integer> randomNumbers = generateLottoNumbers();
            Lotto newLotto = new Lotto(randomNumbers);
            purchasedTickets.add(newLotto);
        }

        return new LottoTickets(purchasedTickets);
    }

    public LottoResult calculateResult(LottoTickets myTickets, int[] winningNumbers, int bonusNumber) {
        Map<Rank, Integer> rankStatistics = calculateRankStatistics(myTickets, winningNumbers, bonusNumber);
        long totalPrizeMoney = calculateTotalPrizeMoney(rankStatistics);
        double profitRate = calculateProfitRate(totalPrizeMoney, myTickets.size());

        return new LottoResult(myTickets, rankStatistics, profitRate);
    }

    private Map<Rank, Integer> calculateRankStatistics(LottoTickets myTickets, int[] winningNumbers, int bonusNumber) {
        Map<Rank, Integer> rankStatistics = initializeRankMap();
        Set<Integer> winningSet = Arrays.stream(winningNumbers)
                .boxed()
                .collect(Collectors.toSet());

        for (Lotto lotto : myTickets.tickets()) {
            Rank rank = determineRank(lotto, winningSet, bonusNumber);
            rankStatistics.merge(rank, 1, Integer::sum);
        }
        return rankStatistics;
    }

    private Map<Rank, Integer> initializeRankMap() {
        Map<Rank, Integer> rankStatistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            rankStatistics.put(rank, 0);
        }
        return rankStatistics;
    }

    private Rank determineRank(Lotto lotto, Set<Integer> winningSet, int bonusNumber) {
        int matchCount = (int) lotto.getNumbers().stream()
                .filter(winningSet::contains)
                .count();
        boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatch);
    }

    private long calculateTotalPrizeMoney(Map<Rank, Integer> rankStatistics) {
        long totalPrizeMoney = 0;
        for (Map.Entry<Rank, Integer> entry : rankStatistics.entrySet()) {
            totalPrizeMoney += (long) entry.getKey().getPrizeMoney() * entry.getValue();
        }
        return totalPrizeMoney;
    }

    private double calculateProfitRate(long totalPrizeMoney, int ticketCount) {
        int purchasedAmount = ticketCount * 1000;
        if (purchasedAmount == 0) {
            return 0.0;
        }

        double profitRate = ((double) totalPrizeMoney / purchasedAmount) * 100.0;
        return Math.round(profitRate * 10.0) / 10.0;
    }

    public List<Integer> generateLottoNumbers() {
        List<Integer> immutableNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        List<Integer> numbers = new ArrayList<>(immutableNumbers);
        Collections.sort(numbers);
        return numbers;
    }
}
