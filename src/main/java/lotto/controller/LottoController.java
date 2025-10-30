package lotto.controller;

import static lotto.global.Constants.LOTTO_PRICE;

import java.util.ArrayList;
import java.util.List;
import lotto.global.LottoNumbersGenerator;
import lotto.model.Lotto;
import lotto.view.InputView;

public class LottoController {

    private final InputView inputView;

    public LottoController(InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {
        int lottoPrice = inputView.readLottoPrice();
        int lottoCount = lottoPrice / LOTTO_PRICE;

        List<Lotto> lottos = purchaseLottos(lottoPrice, lottoCount);
    }

    public List<Lotto> purchaseLottos(int lottoPrice, int lottoCount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            List<Integer> lottoNumbers = LottoNumbersGenerator.generateLottoNumbers();
            Lotto lotto = new Lotto(lottoNumbers);
            lottos.add(lotto);
        }

        return lottos;
    }
}
