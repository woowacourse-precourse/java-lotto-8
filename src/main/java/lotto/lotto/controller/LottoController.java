package lotto.lotto.controller;

import lotto.view.Terminal;

public class LottoController {
    private final Terminal terminal;

    public LottoController(Terminal terminal) {
        this.terminal = terminal;
    }

    public void run() {
        terminal.inputPurchaseAmount();
    }
}
