package lotto;

import lotto.lotto.controller.LottoController;
import lotto.view.Terminal;
import lotto.view.io.Reader;
import lotto.view.io.Writer;

public class Application {
    public static void main(String[] args) {
        Terminal terminal = new Terminal(new Reader(), new Writer());
        LottoController controller = new LottoController(terminal);
        controller.run();
    }
}
