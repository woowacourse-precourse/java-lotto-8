package lotto;

import lotto.Controller.LottoController;
import lotto.Utils.InputParser;
import lotto.Utils.InputValidator;
import lotto.View.ConsoleInput;
import lotto.View.ConsoleOutput;
import lotto.View.ConsoleView;

public class Application {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView(
            new ConsoleInput(),
            new ConsoleOutput());

        LottoController controller = new LottoController(
            view,
            new InputParser(),
            new InputValidator()
        );
        controller.run();
        view.closeConsole();
    }
}
