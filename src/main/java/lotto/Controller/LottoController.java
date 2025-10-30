package lotto.Controller;

import lotto.Model.Lotto;
import lotto.Model.Lottos;
import lotto.Model.NumberGenerator;
import lotto.View.InputView;
import lotto.View.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView = new OutputView();

    private Lottos lottos = new Lottos();

    public LottoController(InputView inputView){
        this.inputView = inputView;
    }

    public void startLotto(){

        inputView.getLottoPrice();
        int lottoCount = inputView.getLottoCount();

        for (int i=0; i<lottoCount; i++){
            Lotto lotto = new Lotto(NumberGenerator.generateNumbers());
            lottos.addLotto(lotto);
        }

        outputView.printInfoOfLotto(lottos);

        inputView.pickWinningNumbers();

        outputView.printResult();

    }

}
