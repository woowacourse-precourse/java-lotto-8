package lotto;

import lotto.controller.LottoController;
import lotto.util.LottoAgency;
import lotto.util.LottoBallGenerator;
import lotto.util.NumbersGenerator;
import lotto.util.RandomLottoBallGenerator;
import lotto.util.RandomNumbersGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        NumbersGenerator numbers = new RandomNumbersGenerator();               // util
        LottoBallGenerator lottoBallGenerator = new RandomLottoBallGenerator(numbers);          // service.generator
        LottoAgency lottoAgency = new LottoAgency(lottoBallGenerator);

        LottoController controller = new LottoController(new InputView(), new OutputView(), lottoAgency);
        controller.start();
    }
}
