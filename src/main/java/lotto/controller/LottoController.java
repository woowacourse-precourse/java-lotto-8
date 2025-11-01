package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import lotto.service.LottoService;

public class LottoController {

    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }


    public void run() {

        System.out.println("구입금액을 입력해 주세요.");
        int price = Integer.parseInt(Console.readLine());

        int lottoCount = price / 1000;

        lottoService.generateTickets(lottoCount, () -> Randoms.pickUniqueNumbersInRange(1,45,6));


        System.out.println("보너스 번호를 입력해 주세요.");
        lottoService.initWinning();

        int bonusNum = Integer.parseInt(Console.readLine());

        lottoService.evaluateWinningResults(bonusNum);
        lottoService.print();
    }
}
