package lotto.ui.input;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.function.Supplier;

public class InputHandler {

    private static final String MONEY_INPUT_DESCRIPTION = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBER_INPUT_DESCRIPTION = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_INPUT_DESCRIPTION = "보너스 번호를 입력해 주세요.";

    private final MoneyEnsurer moneyEnsurer;
    private final WinningNumberEnsurer winningNumberEnsurer;
    private final BonusNumberEnsurer bonusNumberEnsurer;

    public InputHandler(MoneyEnsurer moneyEnsurer,
                        WinningNumberEnsurer winningNumberEnsurer, BonusNumberEnsurer bonusNumberEnsurer) {
        this.moneyEnsurer = moneyEnsurer;
        this.winningNumberEnsurer = winningNumberEnsurer;
        this.bonusNumberEnsurer = bonusNumberEnsurer;
    }

    public Integer inputMoney() {
        Supplier<String> supplier = makeNewSupplier(MONEY_INPUT_DESCRIPTION);
        return moneyEnsurer.executeWithRetry(supplier);
    }

    public List<Integer> inputWinningNumber() {
        Supplier<String> supplier = makeNewSupplier(WINNING_NUMBER_INPUT_DESCRIPTION);
        return winningNumberEnsurer.executeWithRetry(supplier);
    }

    public int inputBonusNumber(List<Integer> winningNumber) {
        Supplier<String> supplier = makeNewSupplier(BONUS_NUMBER_INPUT_DESCRIPTION);
        return bonusNumberEnsurer.executeWithRetry(supplier, winningNumber);
    }

    private Supplier<String> makeNewSupplier(String message) {
        return () -> {
            System.out.println(message);
            return Console.readLine().trim();
        };
    }
}
