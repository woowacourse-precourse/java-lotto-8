package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.service.WinningResult;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        LottoController lottoController = new LottoController(
                new LottoService(new Lotto(List.of(1, 2, 3, 4, 5, 6)), new WinningResult()));
        lottoController.run();
    }
}
