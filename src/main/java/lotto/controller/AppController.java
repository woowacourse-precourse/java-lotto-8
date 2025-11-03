package lotto.controller;

import lotto.domain.RandomLottoNumber;
import lotto.service.LottoService;
import lotto.validation.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppController {
    public static LottoController run() {
        RandomLottoNumber randomLottoNumber = new RandomLottoNumber();
        LottoService lottoService = new LottoService(randomLottoNumber);
        Validator validator = new Validator();
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        return new LottoController(validator, lottoService, inputView, outputView);
    }
}
