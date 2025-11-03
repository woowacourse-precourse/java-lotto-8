package lotto;

import static lotto.LottoConstants.LOTTO_PRICE;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Checker {
    private final Set<Integer> winningNumbers;
    private final int bonusNumber;
    private final Map<Rank, Integer> results;
    private long sum;
    private double rateOfReturn;
    private boolean calculated;
    private boolean used;

    public Checker(Round round) {
        this.winningNumbers = round.getWinningNumbers();
        this.bonusNumber = round.getBonusNumber();
        this.results = Arrays.stream(Rank.values()).collect(Collectors.toMap(rank -> rank, value -> 0));
        this.sum = 0;
        this.rateOfReturn = 0;
        this.calculated = false;
        this.used = false;
    }

    public void checkAndPrintLottoResult(List<Lotto> lottos) {
        if (used) {
            throw new IllegalStateException("[ERROR] 이미 당첨 결과를 확인했습니다.");
        }
        calculateResult(lottos);
        printResult();
        used = true;
    }

    private void printResult() {
        if (!calculated) { // 발생할 수 없음
            throw new IllegalStateException("[ERROR] 당첨 결과를 확인 후 결과를 출력해주세요");
        }

        for (Rank value : Rank.values()) {
            System.out.println(value.message + " - " + results.get(value) + "개");
        }
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", rateOfReturn));
    }

    private void calculateResult(List<Lotto> lottos) {
        if (calculated) { // 발생할 수 없음
            throw new IllegalStateException("[ERROR] 이미 당첨 결과를 확인했습니다.");
        }
        checkLottos(lottos);
        calculateRateOfReturn(lottos.size());
        calculated = true;
    }

    private void calculateRateOfReturn(int count) {
        this.rateOfReturn = (double) sum / (count * LOTTO_PRICE) * 100;
    }

    private void checkLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            Rank rank = checkALotto(lotto);

            results.put(rank, results.get(rank) + 1);
            sum += rank.prize;
        }
    }

    private Rank checkALotto(Lotto lotto) {
        return Rank.getRank(checkWinningNumbers(lotto), checkBonusNumbers(lotto));
    }

    private int checkWinningNumbers(Lotto lotto) {
        return lotto.checkCount(winningNumbers);
    }

    private boolean checkBonusNumbers(Lotto lotto) {
        return lotto.checkBonusNumber(bonusNumber);
    }
}