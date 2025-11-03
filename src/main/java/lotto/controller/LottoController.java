package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private Lotto lotto;
    private final LottoValidator validator;
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputview, OutputView outputView) {
        this.validator = new LottoValidator();
        this.inputView = inputview;
        this.outputView = outputView;
    }

    public void play() {
        String input = inputView.getPurchaseAmount();
        try {
            validator.isRightPurchaseAmount(input);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
