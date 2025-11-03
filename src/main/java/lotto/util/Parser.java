package lotto.util;

import java.util.Arrays;
import lotto.error.UtilException;
import lotto.game.Money;
import lotto.lotto.WinningLotto;

public class Parser {

    public WinningLotto parseWinningLotto(String winningNumbers, String bonusNumber) {
        return new WinningLotto(
                Arrays.stream(winningNumbers.split(","))
                        .map(this::parseInt)
                        .toList(),
                this.parseInt(bonusNumber)
        );
    }

    public Money parseMoney(String money) {
        return new Money(
                this.parseLong(money)
        );
    }

    private Integer parseInt(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new UtilException(e.getMessage());
        }
    }

    private Long parseLong(String number) {
        try {
            return Long.parseLong(number);
        } catch (NumberFormatException e) {
            throw new UtilException(e.getMessage());
        }
    }

}
