package lotto.model;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class WinningNumbers { //당첨 번호
    private static final int LOTTO_MIN = 1;
    private static final int LOTTO_MAX = 45;
    private static final int LOTTO_SIZE = 6;
    private final List<Integer> winningNumbers; //6개  . 왜 private final?

    private final int bonusNumber; //보너스 번호. 왜 private final?


    public WinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        validateSize(winningNumbers,bonusNumber);
        validateDuplicateWinningNumbers(winningNumbers);
        validateDuplicateBonusNum(winningNumbers,bonusNumber);
        validateRangeWinningNumbers(winningNumbers);
        validateRangeBonusNum(bonusNumber);
        //bonusNum 예외 처리 안해줘도 되나?(개수. 입력 안했을 때)
        this.winningNumbers = new ArrayList<>(winningNumbers); //방어적 복사...?
        this.bonusNumber = bonusNumber;
    }

    private void validateRangeBonusNum(int bonusNumber) {
        if(bonusNumber<LOTTO_MIN||bonusNumber>LOTTO_MAX) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 사이여야 합니다.");
        }
    }

    private void validateDuplicateBonusNum(List<Integer> winningNumbers, int bonusNumber) {
        if(winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 이미 당첨 번호에 있는 번호입니다.");
        }
    }

    private void validateRangeWinningNumbers(List<Integer> winningNumbers) {
        for(Integer winningNumber : winningNumbers) {
            if(winningNumber<LOTTO_MIN||winningNumber>LOTTO_MAX) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 사이여야 합니다.");

            }
        }

    }

    private void validateDuplicateWinningNumbers(List<Integer> winningNumbers) {
        if(new HashSet<>(winningNumbers).size() != winningNumbers.size()) {
            throw new IllegalArgumentException("[ERROR] 중복된 번호가 있습니다.");
        }

    }


    private void validateSize(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.size() != LOTTO_SIZE) { //숫자 상수화!(매직넘버)
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }
}
