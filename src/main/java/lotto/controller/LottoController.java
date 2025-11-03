package lotto.controller;

import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.WinningNumbers;
import lotto.model.parser.WinningNumberParser;
import lotto.model.service.LottoCheckService;
import lotto.model.service.LottoGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        try {
            int price = inputView.getLottoPrice();

            LottoGenerator generator = new LottoGenerator(price);
            List<Lotto> lotto = generator.generateLotto();
            outputView.printLottoList(generator.getAmount(), lotto);

            WinningNumbers winningNumbers = new WinningNumbers(
                    WinningNumberParser.splitStringToList(inputView.getWinningNumber()),
                    inputView.getBonusNumber()
            );

            LottoCheckService checkService = new LottoCheckService(winningNumbers);
            outputView.printResult(checkService.getResult(lotto, price));

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}
