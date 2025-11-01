package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            LottoGame game = new LottoGame();
            InputView inputView = new InputView();
            OutputView outputView = new OutputView();
            
            // 구입 금액 입력 및 로또 구매
            int purchaseAmount = getPurchaseAmount(inputView);
            List<Lotto> lottos = game.purchaseLottos(purchaseAmount);
            
            // 구매한 로또 출력
            outputView.printLottoCount(lottos.size());
            outputView.printLottos(lottos);
            
            // 당첨 번호 입력
            WinningNumbers winningNumbers = getWinningNumbers(inputView);
            
            // 당첨 결과 계산 및 출력
            LottoResult result = game.calculateResult(lottos, winningNumbers);
            double profitRate = game.calculateProfitRate(lottos, winningNumbers, purchaseAmount);
            
            outputView.printStatistics(result);
            outputView.printProfitRate(profitRate);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static int getPurchaseAmount(InputView inputView) {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    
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
