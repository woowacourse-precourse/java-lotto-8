package lotto.handler;

import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.util.OutputFormatter;
import lotto.view.OutputView;

public class OutputHandler {

    private final OutputView view;
    private final OutputFormatter formatter;

    public OutputHandler(OutputView view, OutputFormatter formatter) {
        this.view = view;
        this.formatter = formatter;
    }

    public void printLottoNumber(Lottos lottos) {
        String result = formatter.formatLottoNumber(lottos);
        view.print(result);
    }

    public void printResult(LottoResult lottoResult) {
        String result = formatter.formatResult(lottoResult);
        view.print(result);
    }

    public void printError(String message) {
        String result = formatter.formatError(message);
        view.print(result);
    }
}
