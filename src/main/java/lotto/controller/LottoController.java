package lotto.controller;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Amount;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.handler.InputHandler;
import lotto.handler.OutputHandler;
import lotto.service.LottoNumberGenerator;
import lotto.view.OutputView;

public class LottoController {
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    private final LottoNumberGenerator lottoNumberGenerator;

    private final int LOTTO_PRICE = 1_000;

    public LottoController(InputHandler inputHandler, OutputHandler outputHandler,
                           LottoNumberGenerator lottoNumberGenerator) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public void run() {
        Amount amount = inputHandler.readPurchaseAmount();

        // 이부분 분리
        int lottoQuantity = amount.getAmount() / LOTTO_PRICE;
        Lottos lottos = new Lottos(generateLottos(lottoQuantity));
        outputHandler.printLottoNumber(lottos);


        Lotto lotto = inputHandler.readLotto();
        BonusNumber bonusNumber = inputHandler.readBonusNumber();

        // 당첨 확인


        // 결과 출력
        outputHandler.printResult();
    }

    private List<Lotto> generateLottos(int lottoQuantity) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoQuantity; i++) {
            Lotto lotto = lottoNumberGenerator.generate();
            lottos.add(lotto);
        }
        return lottos;
    }
}
