package lotto.domain;

import lotto.view.Message;

import java.util.List;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    // Controller에서 사용할 수 있도록 static 검증 메서드 제공
    public static void validateBonusNumber(Lotto winningNumbers, String inputBonusNumber) {
        int bonusNumber;
        try {
            bonusNumber = Integer.parseInt(inputBonusNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Message.INPUT_TYPE_NUMBER_ERROR.getMessage());
        }

        // Lotto 클래스의 범위 검증 재사용
        winningNumbers.validateRange(List.of(bonusNumber));

        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(Message.BONUS_NUMBER_DUPLICATION_ERROR.getMessage());
        }
    }

    public Rank calculateRank(Lotto userLotto) {
        int matchCount = userLotto.countMatches(winningNumbers);
        boolean matchBonus = userLotto.contains(bonusNumber);
        return Rank.valueOf(matchCount, matchBonus);
    }

    // 내부 생성 시 검증
    private void validate(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(Message.BONUS_NUMBER_DUPLICATION_ERROR.getMessage());
        }
    }
}