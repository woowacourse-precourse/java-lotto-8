package lotto;

import lotto.game.LottoGame;
import lotto.game.LottoMachine;
import lotto.util.InputHandler;
import lotto.util.Parser;
import lotto.util.Printer;
import lotto.util.Reader;

public class Application {
    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler(
                new Reader(),
                new Parser()
        );

        LottoGame game = new LottoGame(
                inputHandler,
                new Printer(),
                new LottoMachine()
        );

        game.run();
    }
}
