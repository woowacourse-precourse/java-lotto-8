package lotto.domain;

import lotto.dto.WinningNumberDTO;
import lotto.util.ErrorMessages;

public class WinningLotto {

    private static final int MINIMUM_BONUS_BOUNDARY = 1;
    private static final int MAXIMUM_BONUS_BOUNDARY = 45;
    private final Lotto winning;
    private final int bonus;

    public WinningLotto(Lotto winning, int bonus) {
        validate(winning, bonus);
        this.winning = winning;
        this.bonus = bonus;
    }

    public Rank match(Lotto userLotto) {
        int matchCount = userLotto.countMatch(winning);
        boolean matchBonus = userLotto.contains(bonus);
        return Rank.valueOf(matchCount, matchBonus);
    }

    public WinningNumberDTO toDto() {
        return new WinningNumberDTO(winning.getNumbers(), bonus);
    }


    private void validate(Lotto winning, int bonus) {
        validateBonusDuplicates(winning, bonus);
        validateBonusRange(bonus);
    }

    private void validateBonusDuplicates(Lotto winning, int bonus) {
        if (winning.contains(bonus)) {
            throw new IllegalArgumentException(
                    ErrorMessages.BONUS_HAS_DUPLICATES.getErrorMessage()
            );
        }
    }

    private void validateBonusRange(int bonus) {
        if (bonus < MINIMUM_BONUS_BOUNDARY || bonus > MAXIMUM_BONUS_BOUNDARY) {
            throw new IllegalArgumentException(
                    ErrorMessages.BONUS_OUT_OF_RANGE.getFormattedErrorMessage(MINIMUM_BONUS_BOUNDARY,
                            MAXIMUM_BONUS_BOUNDARY)
            );
        }
    }
}
