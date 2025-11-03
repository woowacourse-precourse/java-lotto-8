package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class WinningLotto {
    private final Lotto winningLotto;
    private final Integer bonusNumber;

    private final String ERROR_PREFIX = "[ERROR] ";
    private final String ERROR_WINNING_NUMBER_COUNT_MESSAGE = "당첨 번호는 6개를 입력해야 합니다.";
    private final String ERROR_NUMBER_OUT_OF_RANGE_MESSAGE = "당첨 번호는 1 이상 45 이하여야 합니다.";
    private final String ERROR_NUMBER_DUPLICATED_MESSAGE = "당첨 번호는 중복될 수 없습니다.";
    private final String ERROR_BONUS_NUMBER_OUT_OF_RANGE_MESSAGE = "보너스 번호는 1이상 45 이하여야 합니다.";
    private final String ERROR_BONUS_NUMBER_DUPLICATED_MESSAGE = "보너스 번호가 당첨 번호와 중복됩니다.";

    public WinningLotto(List<Integer> winningLotto, int bonusNumber){
        this.winningLotto = new Lotto(winningNumbersValidate(winningLotto));
        bonusNumberValidate(winningLotto, bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public Lotto getWinningLotto(){
        return winningLotto;
    }

    public int getBonusNumber(){
        return bonusNumber;
    }

    public List<Integer> winningNumbersValidate(List<Integer> input){
        List<Integer> winningNumbers = new ArrayList<>();
        if (input.size() != 6) throw new IllegalArgumentException(ERROR_PREFIX + ERROR_WINNING_NUMBER_COUNT_MESSAGE);
        for (Integer Number : input) {
            if (winningNumbers.contains(Number)) throw new IllegalArgumentException(ERROR_PREFIX + ERROR_NUMBER_DUPLICATED_MESSAGE);
            if (Number < 1 || Number > 45) throw new IllegalArgumentException(ERROR_PREFIX + ERROR_NUMBER_OUT_OF_RANGE_MESSAGE);
            winningNumbers.add(Number);
        }
        return winningNumbers;
    }

    public void bonusNumberValidate(List<Integer> winningLotto, int bonusNumber){
        if (bonusNumber < 1 || bonusNumber > 45 ) {
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_BONUS_NUMBER_OUT_OF_RANGE_MESSAGE);
        }
        if (winningLotto.contains(bonusNumber)){
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_BONUS_NUMBER_DUPLICATED_MESSAGE);
        }
    }

    public WinningResult calculateWinningResult(Lotto lotto){
        int matchCount = (int) lotto.getNumbers().stream().filter(num -> winningLotto.getNumbers().contains(num)).count();

        boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);
        return WinningResult.from(matchCount, bonusMatch);
    }
}
