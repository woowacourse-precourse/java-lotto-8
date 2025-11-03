package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private List<Lotto> lottos;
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
            validator.isValidatePurchaseAmount(input);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


    }
}
