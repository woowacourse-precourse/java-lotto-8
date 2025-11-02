package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.controller.LottoController;
import lotto.domain.LottoMachine;
import lotto.adapter.in.ConsoleInputHandler;
import lotto.adapter.out.ConsoleOutputHandler;

public class Application {
    public static void main(String[] args) {
        LottoController lottoController = new LottoController(new ConsoleInputHandler(), new ConsoleOutputHandler(), new LottoMachine());
        lottoController.run();
        Console.close();
    }
}
