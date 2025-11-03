package lotto.lotto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import lotto.error.ErrorCode;
import lotto.error.LottoException;

public class WinningLotto {

    private final List<Integer> winningNumberList;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumberList, int bonusNumber) {
        validate(winningNumberList, bonusNumber);
        this.winningNumberList = new ArrayList<>(winningNumberList);
        this.bonusNumber = bonusNumber;
    }

    public List<Integer> getWinningNumberList() {
        return new ArrayList<>(winningNumberList);
    }

    public Integer getBonusNumber() {
        return bonusNumber;
    }

    private void validate(List<Integer> winningNumberList, int bonusNumber) {
        validateSize(winningNumberList);
        validateDuplicate(winningNumberList);
        winningNumberList.forEach(this::validateValidNumber);

        validateValidNumber(bonusNumber);
    }

    private static void validateSize(List<Integer> winningNumberList) {
        if(winningNumberList.size() != Lotto.NUMBER_COUNT) {
            throw new LottoException(ErrorCode.INVALID_LOTTO_NUMBER_COUNT);
        }
    }

    private static void validateDuplicate(List<Integer> winningNumberList) {
        HashSet<Integer> winningSet = new HashSet<>(winningNumberList);
        if(winningSet.size() != Lotto.NUMBER_COUNT) {
            throw new LottoException(ErrorCode.DUPLICATE_LOTTO_NUMBER);
        }
    }

    private void validateValidNumber(int number) {
        if (number < Lotto.MIN_VALUE || number > Lotto.MAX_VALUE) {
            throw new LottoException(ErrorCode.LOTTO_NUMBER_OUT_OF_RANGE);
        }
    }

}
