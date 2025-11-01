package lotto.Controller;

import lotto.Model.*;
import lotto.View.InputView;
import lotto.View.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView = new OutputView();

    private Lottos lottos = new Lottos();
    private WinningNumber winningNumber;
    private BonusNumber bonusNumber;

    public LottoController(InputView inputView){
        this.inputView = inputView;
    }

    public void startLotto(){

        inputView.inputLottoPrice();
        int lottoCount = inputView.getLottoCount();

        issueLotto(lottoCount);

        outputView.printInfoOfLotto(lottos);

        while (true) {
            try {
                String winningNumbers = inputView.pickWinningNumbers();
                this.winningNumber = new WinningNumber(winningNumbers);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                String bonusNumber = inputView.pickBonusNumber();
                this.bonusNumber = new BonusNumber(bonusNumber);
                break;
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }

        LottoResult lottoResult = new LottoResult();
        LottoChecker.compareBetweenLottoNumbersAndWinningNumbers(lottos, winningNumber, lottoResult);

        outputView.printResult(lottoResult, inputView.getLottoPrice());

    }

    private void issueLotto(int lottoCount) {
        for (int i = 0; i < lottoCount; i++) {
            Lotto lotto = new Lotto(NumberGenerator.generateNumbers());
            lottos.addLotto(lotto);
        }
    }

}
