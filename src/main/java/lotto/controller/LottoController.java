package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import lotto.LottoGame;
import lotto.service.LottoService;

public class LottoController {
    private final LottoService lottoService = new LottoService();

    public void run() {
        System.out.println("구입금액을 입력해 주세요.");
        String amountInput = Console.readLine();
        LottoGame lottoGame = lottoService.setGame(amountInput);

        System.out.println("당첨 번호를 입력해 주세요.");
        String winningNumbersInput = Console.readLine();

        System.out.println("보너스 번호를 입력해 주세요.");
        int bonusNumber = Integer.parseInt(Console.readLine());

        System.out.println("당첨 통계");
        System.out.println("---");
        double rateOfReturn = lottoService.runGame(lottoGame, winningNumbersInput, bonusNumber);

        System.out.printf("총 수익률은 %.1f%%입니다.", rateOfReturn);


    }
}
