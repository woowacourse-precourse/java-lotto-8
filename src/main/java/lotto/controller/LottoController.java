package lotto.controller;

// 흐름 제어자 / 조립자 만.
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView in = new InputView();
    private final OutputView out = new OutputView();
    private final LottoService service = new LottoService();

    public void run() {

    }
}
