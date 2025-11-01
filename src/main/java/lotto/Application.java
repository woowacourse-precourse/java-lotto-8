package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            runLottoGame();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    
    // 로또 게임의 전체 흐름을 관리
    private static void runLottoGame() {
        LottoGame game = new LottoGame();
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        
        int purchaseAmount = getPurchaseAmount(inputView);
        List<Lotto> lottos = game.purchaseLottos(purchaseAmount);
        
        printPurchaseResult(outputView, lottos);
        
        WinningNumbers winningNumbers = getWinningNumbers(inputView);
        printGameResult(game, outputView, lottos, winningNumbers, purchaseAmount);
    }
    
    private static void printPurchaseResult(OutputView outputView, List<Lotto> lottos) {
        outputView.printLottoCount(lottos.size());
        outputView.printLottos(lottos);
    }
    
    private static void printGameResult(LottoGame game, OutputView outputView, 
                                      List<Lotto> lottos, WinningNumbers winningNumbers, 
                                      int purchaseAmount) {
        LottoResult result = game.calculateResult(lottos, winningNumbers);
        double profitRate = game.calculateProfitRate(lottos, winningNumbers, purchaseAmount);
        
        outputView.printStatistics(result);
        outputView.printProfitRate(profitRate);
    }
    
    // 올바른 구입 금액을 입력받을 때까지 반복
    private static int getPurchaseAmount(InputView inputView) {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    
    // 올바른 당첨 번호와 보너스 번호를 입력받을 때까지 반복
    private static WinningNumbers getWinningNumbers(InputView inputView) {
        while (true) {
            try {
                List<Integer> winningNumbers = getValidWinningNumbers(inputView);
                int bonusNumber = getValidBonusNumber(inputView);
                return new WinningNumbers(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    
    private static List<Integer> getValidWinningNumbers(InputView inputView) {
        while (true) {
            try {
                return inputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    
    private static int getValidBonusNumber(InputView inputView) {
        while (true) {
            try {
                return inputView.readBonusNumber();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
