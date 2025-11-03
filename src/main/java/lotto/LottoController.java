package lotto;

import java.util.*;

public class LottoController {

    private InputView inputView = new InputView();
    private OutputView outputView = new OutputView();
    private LottoMachine lottoMachine = new LottoMachine();
    private WinningChecker winningChecker = new WinningChecker();
    private ProfitAnalyzer profitAnalyzer = new ProfitAnalyzer();

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine, WinningChecker winningChecker, ProfitAnalyzer profitAnalyzer){
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
        this.winningChecker = winningChecker;
        this.profitAnalyzer = profitAnalyzer;
    }

    public void run(){

        int money = getValidMoney();

        List<Lotto> lottos = lottoMachine.generateLottos(money);

        outputView.lottoListView(money, lottos);

        List<Integer> winningNumber = getValidWinningNumber();
        int bonusNumber = getValidBonusNumber();

        Map<String, Integer> rankCount = winningChecker.getRankCount(lottos, bonusNumber, winningNumber);

        outputView.lottoResultView(rankCount);

        double profitRate = profitAnalyzer.getProfitRate(rankCount, money);

        outputView.profitRateView(profitRate);
    }

    private int getValidMoney(){
        while(true){
            try{
                return inputView.inputMoney();
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> getValidWinningNumber(){
        while(true){
            try{
                return inputView.inputWinningNumber();
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int getValidBonusNumber(){
        while(true){
            try{
                return inputView.inputBonusNumber();
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
