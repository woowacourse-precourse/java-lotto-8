package lotto.controller;

import lotto.domain.Lotto;
import lotto.record.Result;
import lotto.record.WinNumber;
import lotto.service.Calculator;
import lotto.service.LottoGenerator;
import lotto.view.LottoView;

import java.util.List;

public class LottoController {
    private final LottoView lottoView = new LottoView();
    private final LottoGenerator lottoGenerator = new LottoGenerator();
    private final Calculator calculator = new Calculator();

    public void run() {
        int amount = lottoView.inputAmount();
        int ticket = amount / 1000;

        List<Lotto> lottos = lottoGenerator.generate(ticket);
        lottoView.printLotto(lottos);

        WinNumber win = lottoView.inputWinNumber();
        int bonus = lottoView.inputBonus(win);
        win = WinNumber.set(win.numbers(), bonus);

        Result result = calculator.evaluate(lottos, win);
        lottoView.printStatistics(result, amount);
    }
}
