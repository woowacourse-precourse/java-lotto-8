package lotto;

public class Application {
    public static void main(String[] args) {
        InputParser inputParser = new InputParser();
        InputView inputView = new InputView(inputParser);
        LottoMachine lottoMachine = new LottoMachine();
        OutputView outputView = new OutputView();

        LottoMachineController lottoMachineController = new LottoMachineController(
                inputView,
                lottoMachine,
                outputView);

        lottoMachineController.run();
    }
}
