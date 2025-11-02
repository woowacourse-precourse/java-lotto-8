package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.application.LottoService;
import lotto.application.LottoMachine;
import lotto.adapter.in.ConsoleInputHandler;
import lotto.adapter.out.ConsoleOutputHandler;
import lotto.application.provided.LottoStarter;
import lotto.config.AppConfig;

public class Application {
    public static void main(String[] args) {
        try {
            AppConfig appConfig = new AppConfig();
            LottoStarter lottoStarter = appConfig.lottoStarter();
            lottoStarter.run();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Console.close();
        }
    }
}
