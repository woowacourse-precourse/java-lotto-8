package lotto.input;

import static lotto.exception.ErrorMessageConstants.BONUS_NUMBER_ALREADY_SELECTED;

import lotto.domain.BonusNumber;
import lotto.domain.WinningNumbers;

public class InputManager {

    public static <T> T read(InputReader<T> reader) {

        while (true) {

            try {
                return reader.read();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static BonusNumber readNotSelectedBonusNumber(WinningNumbers winningNumbers) {

        BonusNumberReader bonusNumberReader = new BonusNumberReader();

        while (true) {
            try {
                BonusNumber bonusNumber = read(bonusNumberReader);

                if (winningNumbers.contains(bonusNumber.getValue())) {
                    throw new IllegalArgumentException(BONUS_NUMBER_ALREADY_SELECTED);
                }
                return bonusNumber;

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
