package lotto;

import camp.nextstep.edu.missionutils.Console;
import controller.LottoController;
import domain.*;
import view.InputView;
import view.OutputView;

public class Application {
    public static void main(String[] args) {
        try {
            LottoController lottoController = new LottoController(
                    new InputView(),
                    new OutputView(),
                    new LottoGenerator(),
                    new LottoResult()
            );

            lottoController.run();
        } finally {
            Console.close();
        }
    }
}
