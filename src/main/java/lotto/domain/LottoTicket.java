package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import lotto.exception.LottoTicketError;

public class LottoTicket {

    private final Lotto lotto;
    private final BonusNumber bonusNumber;

    public LottoTicket(Lotto lotto, BonusNumber bonusNumber) {
        validate(lotto, bonusNumber);
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    public Lotto getLotto() {
        return lotto;
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }

    private void validate(Lotto lotto, BonusNumber bonusNumber) {
        validateLottoAndBonusNumberNotNull(lotto, bonusNumber);
        validateLottoAndBonusNumberNoDuplication(lotto, bonusNumber);
    }

    private static void validateLottoAndBonusNumberNotNull(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto == null) {
            throw new IllegalArgumentException(LottoTicketError.INVALID_LOTTO_AND_BONUS_NUMBER_NULL.getMessage());
        }
    }

    private static void validateLottoAndBonusNumberNoDuplication(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto.getNumbers().contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(LottoTicketError.DUPLICATED_LOTTO_AND_BONUS_NUMBER.getMessage());
        }
    }
}
