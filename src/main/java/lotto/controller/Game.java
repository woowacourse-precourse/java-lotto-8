package lotto.controller;

import lotto.view.Input;
import lotto.view.Output;

public class Game {
    private final Input input;
    private final Output output;

    public Game() {
        input = new Input();
        output = new Output();
    }

    public void play() {
        output.requestPurchaseAmount();
        input.consoleInput();
    }
}
