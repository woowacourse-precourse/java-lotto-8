package lotto.model.lottonumber;

import lotto.model.BonusNumber;
import lotto.model.Rank;
import lotto.model.lottonumber.validator.LottoNumberValidator;

import java.util.Arrays;

public class WinningLotto {
    private final Lotto ticket;
    private final BonusNumber bonusNumber;

    private WinningLotto(Lotto ticket, BonusNumber bonusNumber) {
        LottoNumberValidator.validateWinningLotto(ticket, bonusNumber);
        this.ticket = ticket;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto of(final Lotto ticket, final BonusNumber bonusNumber) {
        return new WinningLotto(ticket, bonusNumber);
    }

    public Rank calculateRank(final Lotto userLotto) {
        int matchedCount = getMatchedCount(userLotto);
        boolean containsBonusNumber = hasContainsBonusNumber(userLotto);

        return getRank(matchedCount, containsBonusNumber);
    }

    private int getMatchedCount(final Lotto userLotto) {
        return ticket.getMatchedCount(userLotto.getNumbers());
    }

    private boolean hasContainsBonusNumber(final Lotto userLotto) {
        return userLotto.contains(bonusNumber.number());
    }

    private Rank getRank(final int matchedCount, final boolean containsBonusNumber) {
        return Arrays.stream(Rank.values())
                .filter(rank -> rank.matches(matchedCount, containsBonusNumber))
                .findFirst()
                .orElse(Rank.NONE);
    }
}
