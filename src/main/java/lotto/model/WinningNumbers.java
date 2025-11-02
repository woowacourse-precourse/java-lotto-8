package lotto.model;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class WinningNumbers { //당첨 번호

    private final List<Integer> winningNumbers; //6개  . 왜 private final?

    private final int bonusNumber; //보너스 번호. 왜 private final?


    public WinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        validateSize(winningNumbers,bonusNumber);
        validateDuplicateWinningNumbers(winningNumbers);
        validateDuplicateBonusNum(winningNumbers,bonusNumber);
        validateRange(winningNumbers,bonusNumber);
        this.winningNumbers = new ArrayList<>(winningNumbers); //방어적 복사...?
        this.bonusNumber = bonusNumber;
    }

    private void validateDuplicateBonusNum(List<Integer> winningNumbers, int bonusNumber) {
        if(winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 이미 당첨 번호에 있는 번호입니다.");
        }
    }

    private void validateRange(List<Integer> winningNumbers, int bonusNumber) {
        for(Integer winningNumber : winningNumbers) {
            if(winningNumber<1||winningNumber>45) {
                throw new IllegalArgumentException("Winning number must be between 1 and 45");

            }
        }
        if(bonusNumber<1||bonusNumber>45) {
            throw new IllegalArgumentException("Bonus number must be between 1 and 45");
        }
    }

    private void validateDuplicateWinningNumbers(List<Integer> winningNumbers) {
        if(new HashSet<>(winningNumbers).size() != winningNumbers.size()) {
            throw new IllegalArgumentException("[ERROR] 중복된 번호가 있습니다.");
        }

    }


    private void validateSize(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.size() != 6) { //숫자 상수화!(매직넘버)
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }
}
