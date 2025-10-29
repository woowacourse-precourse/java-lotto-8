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

        int purchaseAmount = savePurchaseAmount();

    }

    private int savePurchaseAmount() {
        while (true) {
            try {
                output.requestPurchaseAmount();
                String purchaseAmount = input.consoleInput();
                return validator.purchaseAmount(purchaseAmount);
            } catch (IllegalArgumentException e) {
                output.errorMessage(e.getMessage());
            }
        }

    }
}
