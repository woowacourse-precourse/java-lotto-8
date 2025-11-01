package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.LottoIssuer;
import lotto.domain.LottoIssuerFactory;
import lotto.presentation.LottoGameController;

public class Application {
    public static void main(String[] args) {
        LottoIssuer lottoIssuer = LottoIssuerFactory.create();
        LottoGameController lottoGameController = new LottoGameController(lottoIssuer);
        lottoGameController.run();
        Console.close();
    }
}
