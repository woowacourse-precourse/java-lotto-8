package lotto;

import static lotto.LottoConstants.LOTTO_MAX_NUMBER;
import static lotto.LottoConstants.LOTTO_MIN_NUMBER;
import static lotto.LottoConstants.LOTTO_NUMBER_COUNT;
import static lotto.LottoConstants.LOTTO_PRICE;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Round {
    private final Set<Integer> winningNumbers;
    private final int bonusNumber;

    private Round(List<Integer> winningNumbers, int bonusNumber) {
        validateWinningNumbers(winningNumbers);
        this.winningNumbers = new HashSet<>(winningNumbers);
        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public static Round makeRound(List<Integer> winningNumbers, int bonusNumber) {
        return new Round(winningNumbers, bonusNumber);
    }

    public static Round makeRound(String winningNumbersString, String bonusNumberString) {
        List<Integer> winningNumbers;
        int bonusNumber;
        try {
            winningNumbers = Arrays.stream(winningNumbersString.split(","))
                    .map(number -> Integer.valueOf(number.trim()))
                    .toList();
            bonusNumber = Integer.parseInt(bonusNumberString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바르지 않은 당첨 번호 또는 보너스 번호 입력입니다.");
        }
        return makeRound(winningNumbers, bonusNumber);
    }


    public void checkAndPrintLottoResult(List<Lotto> lottos) {
        Checker checker = new Checker(this);
        checker.calculateResult(lottos);
        checker.printResult();
    }

    private void validateWinningNumbers(List<Integer> winningNumbers) {
        if (winningNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format("[ERROR] 당첨 번호는 %d개여야 합니다.", LOTTO_NUMBER_COUNT));
        }
        if (winningNumbers.size() != new HashSet<>(winningNumbers).size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }

        winningNumbers.forEach(integer -> {
                    if (integer < LOTTO_MIN_NUMBER || integer > LOTTO_MAX_NUMBER) {
                        throw new IllegalArgumentException(
                                String.format("[ERROR] 당첨 번호는 %d부터 %d 사이의 숫자여야 합니다.", LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
                    }
                }
        );
    }

    private void validateBonusNumber(int bonusNumber) {
        if (this.winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        if (bonusNumber < LOTTO_MIN_NUMBER || bonusNumber > LOTTO_MAX_NUMBER) {
            throw new IllegalArgumentException(
                    String.format("[ERROR] 보너스 번호는 %d부터 %d 사이의 숫자여야 합니다.", LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
        }
    }

    private static class Checker {
        private final Set<Integer> winningNumbers;
        private final int bonusNumber;
        private final Map<Rank, Integer> results;
        private long sum;
        private double rateOfReturn;
        private boolean calculated;

        private Checker(Round round) {
            this.winningNumbers = round.winningNumbers;
            this.bonusNumber = round.bonusNumber;
            this.results = Arrays.stream(Rank.values()).collect(Collectors.toMap(rank -> rank, value -> 0));
            this.sum = 0;
            this.rateOfReturn = 0;
            this.calculated = false;
        }

        public void printResult() {
            if (!calculated) { // 발생할 수 없음
                throw new IllegalStateException("[ERROR] 당첨 결과를 확인 후 결과를 출력해주세요");
            }

            for (Rank value : Rank.values()) {
                System.out.println(value.message + " - " + results.get(value) + "개");
            }
            System.out.println(String.format("총 수익률은 %.1f%%입니다.", rateOfReturn));
        }

        public void calculateResult(List<Lotto> lottos) {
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
}
