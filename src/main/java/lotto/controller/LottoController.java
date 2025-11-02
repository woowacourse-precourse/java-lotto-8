package lotto.controller;

import lotto.util.InputHandler;
import lotto.service.LottoService;
import lotto.domain.Lotto;
import java.util.List;
import lotto.util.OutputHandler;
import lotto.domain.LottoResult;
public class LottoController {

    public static void run(){
        System.out.println("로또 구입 금액을 입력해 주세요.");
        int money = InputHandler.getMoney();
        int lottoCount = LottoService.calculateLottoCount(money);
        List<Lotto> lottos = LottoService.generateLottoNumbers(lottoCount);
        OutputHandler.printPurchased(lottos);

        System.out.println("당첨 번호를 입력해 주세요.");
        Lotto winningNumbers = InputHandler.getWinningNumbers();

        System.out.println("보너스 번호를 입력해 주세요.");
        int bonusNumber = InputHandler.getBonusNumber(winningNumbers);
        
        LottoResult result = LottoService.evaluate(lottos, winningNumbers.getNumbers(), bonusNumber);
        OutputHandler.printResult(result);
        
        double profit = LottoService.calculateProfit(result, money);
        OutputHandler.printProfit(profit);
    }
    
}
