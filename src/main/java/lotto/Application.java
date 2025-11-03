package lotto;

import lotto.controller.LottoController;
import lotto.domain.LottoPublisher;
import lotto.generator.LottoNumberGenerator;
import lotto.generator.RandomLottoNumberGenerator;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        LottoNumberGenerator lottoNumberGenerator = new RandomLottoNumberGenerator();
        LottoPublisher lottoPublisher = new LottoPublisher(lottoNumberGenerator);
        LottoController lottoController = new LottoController(lottoPublisher);
        lottoController.run();
    }
}
