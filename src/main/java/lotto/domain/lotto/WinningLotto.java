package lotto.domain.lotto;

import lotto.interfaces.adapter.outbound.ErrorMessages;

import java.util.List;
import java.util.Map;
import java.util.function.IntSupplier;

public class WinningLotto {
    private final Lotto lotto;
    private final BonusNumber bonusNumber;
    private static final Map<Boolean, IntSupplier> strategy = Map.of(true, () -> 1, false, () -> 0);

    private WinningLotto(Lotto lotto, BonusNumber bonusNumber) {
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto of(List<Integer> numbers) {
        return new WinningLotto(new Lotto(numbers), null);
    }

    public WinningLotto with(BonusNumber bonusNumber) {
        duplicateBonusNumberValidate(bonusNumber);
        return new WinningLotto(this.lotto, bonusNumber);
    }

    public int countMatches(Lotto other) {
        return this.lotto.calculateIncludeMatchesCount(other);
    }

    public int countMatchesIncludeBonusNumber(Lotto other) {
        return countMatches(other) + calculateMatchesBonusNumber(other);
    }

    private int calculateMatchesBonusNumber(Lotto other) {
        checkBonusNumberPresent();
        return bonusNumberHelper(other);
    }

    private int bonusNumberHelper(Lotto other) {
        boolean contains = other.contains(bonusNumber.getNumber());
        return strategy.get(contains).getAsInt();
    }


    private void checkBonusNumberPresent() {
        if (bonusNumber == null) {
            throw new IllegalArgumentException(ErrorMessages.BONUS_NUMBER_NULL_MESSAGE.formatObject());
        }
    }

    private void duplicateBonusNumberValidate(BonusNumber bonusNumber) {
        if (lotto.contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(ErrorMessages.BONUS_NUMBER_DUPLICATE_WITH_WINNING_NUMBERS_MESSAGE.formatObject());
        }
    }
}
