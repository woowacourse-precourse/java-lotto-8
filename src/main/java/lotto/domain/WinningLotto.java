package lotto.domain;

import lotto.util.InputChecker;

import java.util.*;

import static lotto.message.ExceptionMessage.WINNING_HAS_6_EXCEPTION_MESSAGE;

public class WinningLotto {
    private Lotto lotto;
    private Bonus bonus;

    public WinningLotto(String input) {
        validate(input);
        setWinningLotto(input);
    }

    public boolean isContain(int bonus) {
        return lotto.isContain(bonus);
    }

    public int getSameCount(Lotto checkTarget) {
        int count = 0;
        for (int i = 0; i < 6; i++) {
            int num = checkTarget.get(i);
            if (lotto.isContain(num)) {
                count++;
            }
        }
        return count;
    }

    private void validate(String input) {
        InputChecker.isEmpty(input);
    }

    private void setWinningLotto(String input) {
        StringTokenizer tokenizer = new StringTokenizer(input, ",");
        // 입력 순서 유지를 위해 LinkedHashSet 사용
        Set<Integer> duplicateCheckNums = new LinkedHashSet<>();
        for (int i = 0; i < 6; i++) {
            int num = Integer.parseInt(tokenizer.nextToken());
            duplicateCheckNums.add(num);
        }
        isEmpty(tokenizer);
        List<Integer> winningLottoNums = has6Nums(duplicateCheckNums);
        this.lotto = new Lotto(winningLottoNums);
    }

    private void isEmpty(StringTokenizer tokenizer) {
        if (tokenizer.hasMoreTokens()) {
            throw new IllegalArgumentException(WINNING_HAS_6_EXCEPTION_MESSAGE.getMessage());
        }
    }

    private List<Integer> has6Nums(Set<Integer> duplicateCheckNums) {
        if (duplicateCheckNums.size() != 6) {
            throw new IllegalArgumentException(WINNING_HAS_6_EXCEPTION_MESSAGE.getMessage());
        } else {
            return duplicateCheckNums.stream().toList();
        }
    }
}
