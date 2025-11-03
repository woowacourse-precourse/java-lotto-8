package lotto;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoMachine lottoMachine = new LottoMachine();
        WinningChecker winningChecker = new WinningChecker();
        ProfitAnalyzer profitAnalyzer = new ProfitAnalyzer();


        LottoController lottoController = new LottoController(inputView, outputView, lottoMachine, winningChecker, profitAnalyzer);

        try {
            lottoController.run();
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
