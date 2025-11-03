package lotto.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.model.BonusNumber;
import lotto.model.Lotto;
import lotto.model.Lottos;
import lotto.model.PurchaseAmount;
import lotto.model.Rank;
import lotto.model.WinningLotto;
import lotto.model.WinningStatistics;

public class LottoServiceImpl implements LottoService {

    private Lottos lottos;
    private WinningLotto winningLotto;
    private BonusNumber bonusNumber;

    @Override
    public Lottos generateLottos(int amount) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            lottoList.add(Lotto.auto());
        }
        lottos = new Lottos(lottoList);
        return lottos;
    }

    @Override
    public WinningLotto winningLottoNumbers(String numbers) {
        List<Integer> winningLottoNumbers = parseNumbers(numbers);
        winningLotto = new WinningLotto(winningLottoNumbers);
        return winningLotto;
    }

    @Override
    public BonusNumber createBonusNumber(int number) {
        validateWinningLottoExists();
        bonusNumber = new BonusNumber(number, winningLotto);
        return bonusNumber;
    }

    @Override
    public WinningStatistics calculateStatistics(PurchaseAmount purchaseAmount) {
        validateStatisticsReady(purchaseAmount);
        Map<Rank, Integer> counts = initializeCounts();
        List<Integer> winningNumbers = winningLotto.getNumbers();

        for (Lotto lotto : lottos.getLottos()) {
            int matchCount = (int) lotto.getNumbers().stream()
                    .filter(winningNumbers::contains)
                    .count();
            boolean bonusMatched = lotto.getNumbers().contains(bonusNumber.getBonusNumber());
            Rank rank = Rank.determineRank(matchCount, bonusMatched);
            if (rank.isWinning()) {
                counts.put(rank, counts.get(rank) + 1);
            }
        }

        return new WinningStatistics(counts, purchaseAmount.value());
    }

    private List<Integer> parseNumbers(String numbers) {
        return Arrays.stream(numbers.split(","))
                .map(String::trim)
                .map(this::parseNumber)
                .toList();
    }

    private int parseNumber(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private void validateWinningLottoExists() {
        if (winningLotto == null) {
            throw new IllegalStateException("[ERROR] 당첨 번호가 먼저 입력되어야 합니다.");
        }
    }

    private void validateStatisticsReady(PurchaseAmount purchaseAmount) {
        if (lottos == null) {
            throw new IllegalStateException("[ERROR] 로또를 먼저 발행해야 합니다.");
        }
        validateWinningLottoExists();
        if (bonusNumber == null) {
            throw new IllegalStateException("[ERROR] 보너스 번호가 입력되지 않았습니다.");
        }
        if (purchaseAmount == null) {
            throw new IllegalArgumentException("[ERROR] 구매 금액 정보가 필요합니다.");
        }
    }

    private Map<Rank, Integer> initializeCounts() {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.winningRanks()) {
            counts.put(rank, 0);
        }
        return counts;
    }
}
