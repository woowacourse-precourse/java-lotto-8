package lotto;

import lotto.controller.LottoController;
import lotto.domain.LottoNumberGenerator;
import lotto.domain.NumberGenerator;
import lotto.view.ConsoleInput;
import lotto.view.ConsoleOutput;

public class Application {
    public static void main(String[] args) {

        ConsoleInput consoleInput = new ConsoleInput();
        ConsoleOutput consoleOutput = new ConsoleOutput();
        NumberGenerator lottoNumberGenerator = new LottoNumberGenerator();
        LottoController lottoController = new LottoController(consoleInput, consoleOutput, lottoNumberGenerator);

        try {
            lottoController.run();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
