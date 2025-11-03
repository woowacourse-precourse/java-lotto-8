package lotto;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        Parser parser = new Parser();
        OutputView outputView = new OutputView();
        LottoGenerator lottoGenerator = new LottoGenerator();
        LottoService lottoService = new LottoService(lottoGenerator);

        LottoController lottoController = new LottoController(inputView, parser, outputView, lottoService);

        lottoController.run();
    }
}
