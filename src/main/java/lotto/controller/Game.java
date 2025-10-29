package lotto.controller;

import lotto.model.Validator;
import lotto.view.Input;
import lotto.view.Output;

public class Game {
    private final Input input;
    private final Output output;
    private final Validator validator;

    public Game() {
        input = new Input();
        output = new Output();
        validator = new Validator();
    }

    public void play() {
        output.requestPurchaseAmount();
        String purchaseAmount = input.consoleInput();
        validator.purchaseAmount(purchaseAmount);
    }
}
