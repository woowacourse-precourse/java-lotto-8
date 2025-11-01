package lotto.controller;

import lotto.model.*;
import lotto.view.*;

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
        
        LottoResult result = game.calculateResult(lottos, winningNumbers);
        double profitRate = game.calculateProfitRate(lottos, winningNumbers, purchaseAmount);
        printGameResult(outputView, result, profitRate);
    }
    
    private static void printPurchaseResult(OutputView outputView, List<Lotto> lottos) {
        outputView.printLottoCount(lottos.size());
        outputView.printLottos(lottos);
    }
    
    private static void printGameResult(OutputView outputView, LottoResult result, double profitRate) {
        outputView.printStatistics(result);
        outputView.printProfitRate(profitRate);
    }
    
    // 올바른 구입 금액을 입력받을 때까지 반복
    private static int getPurchaseAmount(InputView inputView) {
        return getValidInput(inputView::readPurchaseAmount);
    }
    
    // 올바른 당첨 번호와 보너스 번호를 입력받을 때까지 반복
    private static WinningNumbers getWinningNumbers(InputView inputView) {
        return getValidInput(() -> {
            List<Integer> winningNumbers = getValidInput(inputView::readWinningNumbers);
            int bonusNumber = getValidInput(inputView::readBonusNumber);
            return new WinningNumbers(winningNumbers, bonusNumber);
        });
    }
    
    // 유효한 입력을 받을 때까지 반복하는 공통 메서드
    private static <T> T getValidInput(InputSupplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    
    @FunctionalInterface
    private interface InputSupplier<T> {
        T get() throws IllegalArgumentException;
    }
}
