package lotto;

import camp.nextstep.edu.missionutils.Console;
import controller.InputHandler;
import controller.OutputHandler;
import service.LottoService;
import service.Rank;

import java.util.List;
import java.util.Map;

import static LottoConstant.LottoConstantNumber.*;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        try {
            InputHandler inputHandler = new InputHandler();
            OutputHandler outputHandler = new OutputHandler();
            LottoService lottoService = new LottoService();

            System.out.println("구입금액을 입력해 주세요.");
            String input = Console.readLine();
            int purchaseAmount = inputHandler.validateMoney(input);

            System.out.println();
            List<Lotto> lottos = lottoService.publishLottos(purchaseAmount / MAX_AMOUNT);
            outputHandler.printLottos(lottos);

            System.out.println();
            System.out.println("당첨 번호를 입력해 주세요.");
            String winningNumbersInput = Console.readLine();
            List<Integer> winningNumbers = inputHandler.validateNumbers(winningNumbersInput);

            System.out.println();
            System.out.println("보너스 번호를 입력해 주세요.");
            String bonusNumberInput = Console.readLine();
            int bonusNumber = inputHandler.validateBonus(bonusNumberInput, winningNumbers);

            Map<Rank, Long> results = lottoService.checkResults(lottos, winningNumbers, bonusNumber);
            outputHandler.printResults(results);

            double profitRate = lottoService.getProfitRate(results, purchaseAmount);
            outputHandler.printProfitRate(profitRate);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
