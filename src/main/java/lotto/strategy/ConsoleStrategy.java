package lotto.strategy;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleStrategy implements InputStrategy {
    @Override
    public String getPurchaseAmount() {
        return Console.readLine();
    }

    @Override
    public String getWinningNumbers() {
        return Console.readLine();
    }

    @Override
    public String getBonusNumber() {
        return Console.readLine();
    }
}
