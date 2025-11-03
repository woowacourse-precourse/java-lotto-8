package lotto.view;

import lotto.domain.Lottos;
import lotto.domain.Result;

public class Viewer {

    private final OutputView outputView;
    private final InputView inputView;

    public Viewer(OutputView outputView, InputView inputView) {
        this.outputView = outputView;
        this.inputView = inputView;
    }

    public int readPurchaseAmount() {
        return inputView.readPurchaseAmount();
    }

    public void printResult(Result result) {
        outputView.printResult(result);
    }

    public void printLottos(Lottos lottos) {
        outputView.printLottos(lottos);
    }
}
